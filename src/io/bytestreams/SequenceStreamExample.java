package io.bytestreams;

import java.io.*;
import java.util.Enumeration;
import java.util.Vector;

public class SequenceStreamExample {

    static void main(String[] args) throws IOException {
        File f1 = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/file1.txt");
        File f2 = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/file2.txt");
        String data = "This is data from a byte array.";
        byte[] bytes = data.getBytes();

        FileInputStream fin1 = new FileInputStream(f1);
        FileInputStream fin2 = new FileInputStream(f2);
        ByteArrayInputStream bin = new ByteArrayInputStream(bytes);

        // We use Vector to store multiple InputStreams and get them as an Enumeration!
        Vector<InputStream> vector = new Vector<>();
        vector.add(fin1);
        vector.add(fin2);
        vector.add(bin);

        Enumeration<InputStream> enumeration = vector.elements();

        // Ways of building a SequenceInputStream
//         sis = new SequenceInputStream(fin1, fin2);
//        SequenceInputStream sis = new SequenceInputStream(new SequenceInputStream(fin1, fin2), bin);

        // Using the constructor that takes an Enumeration of InputStreams (can take multiple InputStreams)!
        SequenceInputStream sis = new SequenceInputStream(enumeration);

        int read = 0;
        try (sis; fin1; fin2; bin) {
            while ((read = sis.read()) != -1) {
                System.out.print((char) read);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

//        fin1.close();
//        fin2.close();
//        bin.close();
//        sis.close();
    }
}
