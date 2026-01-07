package com.nitch_corp.paiya.Shared.storage;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@Tag(name = "File Storage", description = "API pour accéder aux fichiers stockés (QR codes, images)")
@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class FileStorageController {

    private final LocalFileStorageService fileStorageService;

    @GetMapping("/qrcodes/{fileName:.+}")
    @Operation(summary = "Récupérer un QR code", description = "Récupère un fichier QR code par son nom")
    public ResponseEntity<Resource> getQrCode(
            @Parameter(description = "Nom du fichier QR code", required = true)
            @PathVariable String fileName) {
        
        log.info("Récupération QR code: {}", fileName);
        
        try {
            byte[] fileContent = fileStorageService.downloadFileAsBytes(fileName, "qrcode");
            LocalFileStorageService.FileMetadata metadata = fileStorageService.getFileMetadata(fileName, "qrcode");
            
            ByteArrayResource resource = new ByteArrayResource(fileContent);
            
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(metadata.getContentType()))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fileName + "\"")
                    .contentLength(metadata.getSize())
                    .body(resource);
        } catch (Exception e) {
            log.error("Erreur lors de la récupération du QR code: {}", fileName, e);
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/images/{fileName:.+}")
    @Operation(summary = "Récupérer une image", description = "Récupère un fichier image par son nom")
    public ResponseEntity<Resource> getImage(
            @Parameter(description = "Nom du fichier image", required = true)
            @PathVariable String fileName) {
        
        log.info("Récupération image: {}", fileName);
        
        try {
            byte[] fileContent = fileStorageService.downloadFileAsBytes(fileName, "image");
            LocalFileStorageService.FileMetadata metadata = fileStorageService.getFileMetadata(fileName, "image");
            
            ByteArrayResource resource = new ByteArrayResource(fileContent);
            
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(metadata.getContentType()))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + fileName + "\"")
                    .contentLength(metadata.getSize())
                    .body(resource);
        } catch (Exception e) {
            log.error("Erreur lors de la récupération de l'image: {}", fileName, e);
            return ResponseEntity.notFound().build();
        }
    }
}

