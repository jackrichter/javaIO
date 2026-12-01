package io.characterstreams;

import java.io.*;
import java.nio.charset.Charset;

public class FileReaderAndWriterExample {

    static void main(String[] args) throws IOException {
        File file = new File("D:\\Udemy9\\JavaIO-NIO-NIO2\\MyCharDocs\\Frankenstein.txt");
        File outputFile = new File("D:\\Udemy9\\JavaIO-NIO-NIO2\\MyCharDocs\\BookInformation.txt");

        // Create the output file if it doesn't exist
        if (!outputFile.exists()) {
            outputFile.createNewFile();
        }

        System.out.println("Default charset in this system: " + Charset.defaultCharset());

//        FileReader reader = new FileReader(file, StandardCharsets.UTF_8);     // UTF_8 is the standard
//        Reader reader = Reader.nullReader();      // equivalent to '= null;' Java 11
        Reader reader = new FileReader(file);
        Writer writer = new FileWriter(outputFile);

        try (reader; writer){
            int charRead = 0;
            while ((charRead = reader.read()) != -1) {
                System.out.print((char)charRead);
                if (charRead == '*') {
                    break;
                }
                writer.write(charRead);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
