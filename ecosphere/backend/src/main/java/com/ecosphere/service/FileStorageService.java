package com.ecosphere.service;

import com.ecosphere.exception.BadRequestException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Set;
import java.util.UUID;

@Slf4j
@Service
public class FileStorageService {

    private static final Set<String> ALLOWED_IMAGE_TYPES =
            Set.of("image/jpeg", "image/png", "image/gif", "image/webp");
    private static final Set<String> ALLOWED_PROOF_TYPES =
            Set.of("image/jpeg", "image/png", "application/pdf", "image/gif");

    @Value("${app.upload-dir}")
    private String uploadDir;

    @Value("${app.base-url}")
    private String baseUrl;

    public String store(MultipartFile file, String subFolder) {
        validateFile(file, ALLOWED_IMAGE_TYPES);
        return saveFile(file, subFolder);
    }

    public String storeProof(MultipartFile file, String subFolder) {
        validateFile(file, ALLOWED_PROOF_TYPES);
        return saveFile(file, subFolder);
    }

    private void validateFile(MultipartFile file, Set<String> allowedTypes) {
        if (file.isEmpty()) {
            throw new BadRequestException("File is empty");
        }
        String contentType = file.getContentType();
        if (contentType == null || !allowedTypes.contains(contentType)) {
            throw new BadRequestException("File type not allowed: " + contentType);
        }
    }

    private String saveFile(MultipartFile file, String subFolder) {
        try {
            String originalFileName = StringUtils.cleanPath(
                    file.getOriginalFilename() != null ? file.getOriginalFilename() : "file");
            String extension = "";
            int dotIndex = originalFileName.lastIndexOf('.');
            if (dotIndex >= 0) {
                extension = originalFileName.substring(dotIndex);
            }
            String fileName = UUID.randomUUID() + extension;

            Path targetDir = Paths.get(uploadDir).resolve(subFolder);
            Files.createDirectories(targetDir);

            Path targetPath = targetDir.resolve(fileName);
            Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

            String relativePath = subFolder + "/" + fileName;
            log.debug("File stored: {}", relativePath);
            return baseUrl + "/api/files/" + relativePath;
        } catch (IOException ex) {
            throw new RuntimeException("Failed to store file: " + ex.getMessage(), ex);
        }
    }

    public void delete(String fileUrl) {
        try {
            String relativePath = fileUrl.replace(baseUrl + "/api/files/", "");
            Path filePath = Paths.get(uploadDir).resolve(relativePath);
            Files.deleteIfExists(filePath);
        } catch (IOException ex) {
            log.warn("Failed to delete file: {}", ex.getMessage());
        }
    }
}
