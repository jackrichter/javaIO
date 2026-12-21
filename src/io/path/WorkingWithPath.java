package io.path;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Stream;

public class WorkingWithPath {

    static void main(String[] args) throws IOException {

        // Path object creation
        Path pathTrial1 = Paths.get("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/DataFile.txt");
        Path pathTrial2 = Paths.get("D:", "Udemy9", "JavaIO-NIO-NIO2", "MyDocuments", "DataFile.txt");   // \ -> Linux, \ -> mac, windows

        Path path = Path.of("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/DataFile.txt");
        System.out.println(path.getFileName());
        System.out.println(path.getParent());
        System.out.println(path.getFileSystem());

        // Resolve, relativize
        Path pathRoot = Paths.get("D:/Udemy9/JavaIO-NIO-NIO2");
        Path pathChild = Paths.get("MyDocuments", "DataFile.txt");

        Path resolved = pathRoot.resolve(pathChild);
        System.out.println(resolved.toAbsolutePath());

        Path pathRoot2 = Paths.get("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/DatafileSibling.txt");
        Path resolved2 = pathRoot2.resolveSibling(pathChild);
        System.out.println(resolved2.getFileName());    // DataFile.txt

        // Relativize - The opposite of resolve - constructing a relative path
        Path dir = Path.of("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments");
        Path relativizedPath = dir.relativize(path);
        System.out.println(relativizedPath);

        // Files: Read
        System.out.println(Files.exists(path));

        try (BufferedReader reader = Files.newBufferedReader(path)) {

            String line = reader.readLine();
            while (line != null) {
                System.out.println(line);
                line = reader.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // shorter alternative 1
        try (Stream<String> lines = Files.lines(path)) {
            lines.forEach(System.out::println);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // shorter alternative 2
        Files.lines(path).forEach(line -> System.out.println(line));    // Or (System.out::println)

        // Files: Write
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardOpenOption.APPEND)) {
            writer.write("Hello, my appended note :)");
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
//        Files.readAllLines(path).forEach(System.out::println);    // Attn. This is a real nice solution!
        byte[] bytes = Files.newInputStream(path).readAllBytes();   // The teacher's solution
        System.out.println(new String(bytes));

        // Check the files in a directory
        Path dirPath = Path.of("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments");
        Files.newDirectoryStream(dirPath, "*.txt").forEach(element -> System.out.println(element.getFileName()));
        Files.newDirectoryStream(dirPath).forEach(System.out::println);     // Print the entire path as well as the file name

//        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {        // This is using NIO
//            for (Path file : stream) {
//                System.out.println(file.getFileName());
//            }
//        } catch (IOException e) {
//            e.printStackTrace();
//        }

        // Create a new file
        Path pathRoot3 = Path.of("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/MyNewFile.txt");
        Files.createFile(pathRoot3);
    }
}
