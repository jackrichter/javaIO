package io.nio2;

import java.io.IOException;
import java.net.URI;
import java.nio.file.*;
import java.nio.file.spi.FileSystemProvider;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class FileSystemNIO {

    static void main(String[] args) throws IOException {

        List<FileSystemProvider> providers = FileSystemProvider.installedProviders();
        providers.forEach(System.out::println);

        FileSystem defaultFileSystem = providers.get(0).getFileSystem(URI.create("file:///"));
        System.out.println(defaultFileSystem);

        System.out.println(defaultFileSystem == FileSystems.getDefault());

        defaultFileSystem.getRootDirectories().forEach(System.out::println);

        defaultFileSystem.getFileStores().forEach(e -> System.out.println(e.name() + " -- " + e.type()));

        // Create directories
        FileSystemProvider systemProvider = providers.get(0);
        URI dirUri = URI.create("file:///D:/Udemy9/JavaIO-NIO-NIO2/Temp");
        Path dirPath = Paths.get(dirUri);
        if (!systemProvider.exists(dirPath)) {
            systemProvider.createDirectory(dirPath);
        }

        // Create file
        URI fileUri = URI.create("file:///D:/Udemy9/JavaIO-NIO-NIO2/Temp/nio2File.txt");
        Path filePath = Paths.get(fileUri);
        Files.createFile(filePath);
    }
}
