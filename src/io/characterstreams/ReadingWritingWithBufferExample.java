package io.characterstreams;

import java.io.*;

public class ReadingWritingWithBufferExample {

    static void main(String[] args) throws IOException {
        File file = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyCharDocs/Frankenstein.txt");
        File outFile = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyCharDocs/FrankensteinCopy.txt");
        outFile.createNewFile();
        System.out.println(outFile.exists());

        Reader reader = new FileReader(file);
        Writer writer = new FileWriter(outFile);
        char[] buffer = new char[1024];

        while (reader.read(buffer) != -1) {
            writer.write(buffer);
        }

        reader.close();
        writer.close();
    }
}
