package ru.vk.education.job.cli;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class FileService {
    private final Path path;

    public FileService(String fileName) {
        path = Path.of(fileName);
    }

    public void saveCommand(String command) throws IOException {
        if (!Files.exists(path)) {
            Files.createFile(path);
        }
        Files.writeString(path,command + System.lineSeparator(), StandardOpenOption.APPEND);
    }

    public List<String> getCommands() throws IOException {
        if (Files.exists(path)) {
            return Files.readAllLines(path);
        } else {
            return new ArrayList<>();
        }
    }
}
