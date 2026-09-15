package com.nitch_corp.paiya.shared.external.storage;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class LocalFileService {

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    private static final DateTimeFormatter TIMESTAMP_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private Path getUploadPath() {
        return Paths.get(uploadDir).toAbsolutePath();
    }

    public FileUploadResponse uploadFile(MultipartFile file, String fileType) {
        return uploadFile(file, fileType, null);
    }

    public FileUploadResponse uploadFile(MultipartFile file, String fileType, String customFileName) {
        try {
            String fileName = customFileName != null ? customFileName : generateUniqueFileName(file.getOriginalFilename());
            Path typeDir = getUploadPath().resolve(fileType);
            Files.createDirectories(typeDir);

            Path filePath = typeDir.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            String fileUrl = "/api/files/" + fileType + "/" + fileName;

            log.info("Fichier uploadé: {} -> {}", file.getOriginalFilename(), filePath);

            return FileUploadResponse.builder()
                    .fileName(fileName)
                    .fileUrl(fileUrl)
                    .contentType(file.getContentType())
                    .fileSize(file.getSize())
                    .directoryName(fileType)
                    .uploadedAt(LocalDateTime.now())
                    .build();
        } catch (IOException e) {
            log.error("Erreur upload fichier: {}", e.getMessage(), e);
            throw new RuntimeException("Échec upload fichier", e);
        }
    }

    public List<FileUploadResponse> uploadMultipleFiles(List<MultipartFile> files, String fileType) {
        List<FileUploadResponse> results = new ArrayList<>();
        for (MultipartFile file : files) {
            try {
                results.add(uploadFile(file, fileType));
            } catch (Exception e) {
                log.error("Erreur upload fichier {}: {}", file.getOriginalFilename(), e.getMessage(), e);
            }
        }
        log.info("{} fichiers uploadés sur {} dans {}", results.size(), files.size(), fileType);
        return results;
    }

    public boolean deleteFile(String fileName, String fileType) {
        try {
            Path filePath = getUploadPath().resolve(fileType).resolve(fileName);
            boolean deleted = Files.deleteIfExists(filePath);
            if (deleted) {
                log.info("Fichier supprimé: {}", filePath);
            } else {
                log.warn("Fichier non trouvé: {}", filePath);
            }
            return deleted;
        } catch (IOException e) {
            log.error("Erreur suppression fichier: {}", e.getMessage(), e);
            return false;
        }
    }

    public String getFileUrl(String fileName, String fileType) {
        return "/api/files/" + fileType + "/" + fileName;
    }

    public boolean fileExists(String fileName, String fileType) {
        Path filePath = getUploadPath().resolve(fileType).resolve(fileName);
        return Files.exists(filePath);
    }

    public List<FileMetadata> listFiles(String fileType) {
        List<FileMetadata> files = new ArrayList<>();
        Path typeDir = getUploadPath().resolve(fileType);
        if (!Files.exists(typeDir)) {
            return files;
        }
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(typeDir)) {
            for (Path path : stream) {
                if (Files.isRegularFile(path)) {
                    files.add(FileMetadata.builder()
                            .fileName(path.getFileName().toString())
                            .fileSize(Files.size(path))
                            .lastModified(Files.getLastModifiedTime(path).toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime())
                            .directoryName(fileType)
                            .createdAt(LocalDateTime.now())
                            .build());
                }
            }
        } catch (IOException e) {
            log.error("Erreur listage fichiers: {}", e.getMessage(), e);
        }
        return files;
    }

    public byte[] downloadFileAsBytes(String fileName, String fileType) {
        try {
            Path filePath = getUploadPath().resolve(fileType).resolve(fileName);
            return Files.readAllBytes(filePath);
        } catch (IOException e) {
            log.error("Erreur téléchargement fichier: {}", e.getMessage(), e);
            throw new RuntimeException("Échec téléchargement fichier", e);
        }
    }

    public String extractFileNameFromUrl(String fileUrl) {
        if (fileUrl == null || fileUrl.isEmpty()) {
            return null;
        }
        try {
            String[] parts = fileUrl.split("/");
            if (parts.length > 0) {
                return parts[parts.length - 1];
            }
            return null;
        } catch (Exception e) {
            log.error("Erreur extraction nom fichier depuis URL: {}", fileUrl, e);
            return null;
        }
    }

    public List<String> extractFileNamesFromUrls(List<String> fileUrls) {
        if (fileUrls == null || fileUrls.isEmpty()) {
            return List.of();
        }
        return fileUrls.stream()
                .map(this::extractFileNameFromUrl)
                .filter(fileName -> fileName != null && !fileName.isEmpty())
                .toList();
    }

    private String generateUniqueFileName(String originalFileName) {
        String extension = "";
        if (originalFileName != null && originalFileName.contains(".")) {
            extension = originalFileName.substring(originalFileName.lastIndexOf("."));
        }
        String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMATTER);
        return UUID.randomUUID() + "_" + timestamp + extension;
    }

    @lombok.Builder
    @lombok.Data
    public static class FileUploadResponse {
        private String fileName;
        private String fileUrl;
        private String contentType;
        private long fileSize;
        private String directoryName;
        private LocalDateTime uploadedAt;
    }

    @lombok.Builder
    @lombok.Data
    public static class FileMetadata {
        private String fileName;
        private long fileSize;
        private LocalDateTime lastModified;
        private String directoryName;
        private LocalDateTime createdAt;
    }
}
