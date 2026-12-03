package io.characterstreams;

import java.io.*;
import java.time.Duration;
import java.time.Instant;

/// # ***Flexibility and Performance***
public class BufferedCharactersStreamExample {

    static void main(String[] args) throws IOException {
        File file = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyCharDocs/Frankenstein.txt");
        File outFile = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyCharDocs/ACopy.txt");
        outFile.createNewFile();

//        FileReader reader = new FileReader(file);
//        FileWriter writer = new FileWriter(outFile);
        var reader = new BufferedReader(new FileReader(file));
        var writer = new BufferedWriter(new FileWriter(outFile));

        try (reader; writer) {
            char[] buffer = new char[Math.toIntExact(file.length())];
            Instant start = Instant.now();

            // Most efficient. Fastest.
//            int read;
//            while ((read = reader.read(buffer)) != -1) {
//                writer.write(buffer, 0, read);
//                System.out.println(buffer);
//            }

//            int charRead = 0;
//            while ((charRead = reader.read()) != -1) {
//                writer.write(charRead);
//                System.out.print((char)charRead);
//            }

//            String lineRead = "";
//            while((lineRead = reader.readLine()) != null) {
//                writer.write(lineRead);
//                writer.newLine();
//                System.out.println(lineRead);
//            }

            // Using streams to print the filtered content to file
            reader.lines()
                    .filter(line -> line.contains("Frankenstein"))
                    .map(String::toUpperCase)
                    .forEach(line -> {
                        try {
                            writer.write(line);
                            writer.newLine();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });

            Instant end = Instant.now();
            System.out.println("Time taken: " + Duration.between(start, end).getNano() + " nanoseconds");
        }
    }
}
