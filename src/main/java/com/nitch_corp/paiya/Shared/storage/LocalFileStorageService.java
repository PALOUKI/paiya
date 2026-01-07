package com.nitch_corp.paiya.Shared.storage;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.modulith.NamedInterface;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@NamedInterface
@Service
@Slf4j
public class LocalFileStorageService {

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    @Value("${server.servlet.context-path:/api}")
    private String contextPath;

    @Value("${server.port:9081}")
    private String serverPort;

    private Path fileStorageLocation;

    @PostConstruct
    public void init() {
        this.fileStorageLocation = Paths.get(uploadDir).toAbsolutePath().normalize();

        try {
            Files.createDirectories(this.fileStorageLocation);
            Files.createDirectories(this.fileStorageLocation.resolve("images"));
            Files.createDirectories(this.fileStorageLocation.resolve("qrcodes"));

            log.info("Répertoire de stockage initialisé: {}", this.fileStorageLocation);
        } catch (Exception ex) {
            throw new FileStorageException("Impossible de créer le répertoire de stockage", ex);
        }
    }

    public FileUploadResponse uploadFile(MultipartFile file, String fileType) {
        String fileName = storeFile(file, fileType);
        String fileUrl = generateFileUrl(fileName, fileType);

        return new FileUploadResponse(fileName, fileUrl, file.getContentType(), file.getSize());
    }

    public List<FileUploadResponse> uploadMultipleFiles(List<MultipartFile> files, String fileType) {
        List<FileUploadResponse> responses = new ArrayList<>();

        for (MultipartFile file : files) {
            responses.add(uploadFile(file, fileType));
        }

        return responses;
    }

    public String uploadFromBytes(byte[] content, String fileName, String fileType) {
        try {
            Path targetLocation = resolveFilePath(fileName, fileType);
            Files.write(targetLocation, content);

            log.info("Fichier stocké: {}", targetLocation);
            return generateFileUrl(fileName, fileType);
        } catch (IOException ex) {
            throw new FileStorageException("Impossible de stocker le fichier " + fileName, ex);
        }
    }

    public void deleteFile(String fileName, String fileType) {
        try {
            Path filePath = resolveFilePath(fileName, fileType);
            Files.deleteIfExists(filePath);
            log.info("Fichier supprimé: {}", filePath);
        } catch (IOException ex) {
            log.error("Impossible de supprimer le fichier: {}", fileName, ex);
            throw new FileStorageException("Impossible de supprimer le fichier " + fileName, ex);
        }
    }

    public byte[] downloadFileAsBytes(String fileName, String fileType) {
        try {
            Path filePath = resolveFilePath(fileName, fileType);
            return Files.readAllBytes(filePath);
        } catch (IOException ex) {
            log.error("Impossible de lire le fichier: {}", fileName, ex);
            throw new FileStorageException("Impossible de lire le fichier " + fileName, ex);
        }
    }

    public FileMetadata getFileMetadata(String fileName, String fileType) {
        try {
            Path filePath = resolveFilePath(fileName, fileType);

            if (!Files.exists(filePath)) {
                throw new FileStorageException("Fichier non trouvé: " + fileName);
            }

            String contentType = Files.probeContentType(filePath);
            if (contentType == null) {
                contentType = "application/octet-stream";
            }

            long size = Files.size(filePath);

            return new FileMetadata(fileName, contentType, size);
        } catch (IOException ex) {
            log.error("Impossible de récupérer les métadonnées du fichier: {}", fileName, ex);
            throw new FileStorageException("Impossible de récupérer les métadonnées du fichier " + fileName, ex);
        }
    }

    public String extractFileNameFromUrl(String fileUrl) {
        if (fileUrl == null || fileUrl.isEmpty()) {
            return null;
        }

        String[] parts = fileUrl.split("/");
        return parts[parts.length - 1];
    }

    public List<String> extractFileNamesFromUrls(List<String> fileUrls) {
        List<String> fileNames = new ArrayList<>();

        for (String url : fileUrls) {
            String fileName = extractFileNameFromUrl(url);
            if (fileName != null) {
                fileNames.add(fileName);
            }
        }

        return fileNames;
    }

    private String storeFile(MultipartFile file, String fileType) {
        String originalFileName = file.getOriginalFilename();
        String fileExtension = "";

        if (originalFileName != null && originalFileName.contains(".")) {
            fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
        }

        String fileName = UUID.randomUUID().toString() + fileExtension;

        try {
            if (fileName.contains("..")) {
                throw new FileStorageException("Le nom du fichier contient une séquence de chemin invalide " + fileName);
            }

            Path targetLocation = resolveFilePath(fileName, fileType);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

            log.info("Fichier stocké: {}", targetLocation);
            return fileName;
        } catch (IOException ex) {
            throw new FileStorageException("Impossible de stocker le fichier " + fileName, ex);
        }
    }

    private Path resolveFilePath(String fileName, String fileType) {
        String subFolder = fileType.toLowerCase().equals("image") ? "images" : "qrcodes";
        return this.fileStorageLocation.resolve(subFolder).resolve(fileName).normalize();
    }

    private String generateFileUrl(String fileName, String fileType) {
        String subFolder = fileType.toLowerCase().equals("image") ? "images" : "qrcodes";
        return String.format("http://localhost:%s%s/files/%s/%s",
            serverPort, contextPath, subFolder, fileName);
    }

    public static class FileUploadResponse {
        private final String fileName;
        private final String fileUrl;
        private final String contentType;
        private final long size;

        public FileUploadResponse(String fileName, String fileUrl, String contentType, long size) {
            this.fileName = fileName;
            this.fileUrl = fileUrl;
            this.contentType = contentType;
            this.size = size;
        }

        public String getFileName() { return fileName; }
        public String getFileUrl() { return fileUrl; }
        public String getContentType() { return contentType; }
        public long getSize() { return size; }
    }

    public static class FileMetadata {
        private final String fileName;
        private final String contentType;
        private final long size;

        public FileMetadata(String fileName, String contentType, long size) {
            this.fileName = fileName;
            this.contentType = contentType;
            this.size = size;
        }

        public String getFileName() { return fileName; }
        public String getContentType() { return contentType; }
        public long getSize() { return size; }
    }

    public static class FileStorageException extends RuntimeException {
        public FileStorageException(String message) {
            super(message);
        }

        public FileStorageException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}

