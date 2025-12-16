package com.selfcdn.infrastructure.controllers;

import com.selfcdn.application.image.ImageDTO;
import com.selfcdn.application.usecases.GetImage;
import com.selfcdn.application.usecases.UploadImage;
import com.selfcdn.domain.exception.CacheFileNotFoundException;
import com.selfcdn.domain.exception.CacheSavingException;

import com.selfcdn.domain.exception.ImageNotFoundException;
import com.selfcdn.domain.exception.StorageFileNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;

import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@RestController
@RequiredArgsConstructor
@RequestMapping("/image")
public class ImageController {
    private final UploadImage uploadImage;
    private final GetImage getImage;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String uploadImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam("extension") String extension,
            @RequestParam(value = "cdStorageConfig", required = false) Integer cdStorageConfig
    ) throws CacheSavingException, IOException {
        Path tempFile = Files.createTempFile("upload-", extension); // passar o tempdirectory
        file.transferTo(tempFile);

        ImageDTO imageDTO = new ImageDTO();
        imageDTO.setFilePath(tempFile.toString());
        imageDTO.setExtension(extension);
        imageDTO.setCdStorageConfig(cdStorageConfig);

        String oid = uploadImage.execute(imageDTO);

        return ServletUriComponentsBuilder.fromCurrentRequestUri()
                .replacePath("/image/" + oid)
                .toUriString();
    }

    @GetMapping(value = "/{oid}")
    public ResponseEntity<Resource> getImage(@PathVariable String oid) throws StorageFileNotFoundException, CacheSavingException{
        try {
            String imagePath = getImage.execute(oid);
            Path filePath = Path.of(imagePath);

            Resource resource = new FileSystemResource(filePath);

            MediaType mediaType = MediaTypeFactory.getMediaType(resource)
                    .orElse(MediaType.APPLICATION_OCTET_STREAM);

            return ResponseEntity.ok()
                    .contentType(mediaType)
                    .body(resource);
        } catch (ImageNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
//        catch (CacheFileNotFoundException e) {
//            return ResponseEntity.notFound().build();
//        }
    }

}
