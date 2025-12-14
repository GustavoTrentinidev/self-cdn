package com.selfcdn.application.environment;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

// validar funcionamento
@Component
public class EnvironmentDetails {

    private Path tempDirectory;

    @PostConstruct
    public void init() throws IOException {
        String baseTmp = System.getProperty("java.io.tmpdir");
        this.tempDirectory = Paths.get(baseTmp, "selfcdn");
        Files.createDirectories(this.tempDirectory);
    }

    public Path getTempDirectory() {
        return tempDirectory;
    }

    public Path resolve(String filename) {
        return tempDirectory.resolve(filename);
    }

}
