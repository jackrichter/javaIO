package io.bytestreams;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class BufferedStreamExample {

    static void main(String[] args) {

        File file = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/DataFile.txt");

        try (FileInputStream in = new FileInputStream(file);
             BufferedInputStream bufferedInput = new BufferedInputStream(in);) {

            int byteRead =0;
            while ((byteRead = in.read()) != -1) {
                System.out.print(byteRead);
                // Process the data
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
