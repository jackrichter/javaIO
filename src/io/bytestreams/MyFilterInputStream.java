package io.bytestreams;

import java.io.*;

public class MyFilterInputStream {

    static void main(String[] args) throws IOException {

        File data = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/file1.txt");
        FileInputStream fis = new FileInputStream(data);
        FilterInputStream filter = new BufferedInputStream(fis); // Because FilterInputStream is protected, we have to use a subclass as the implementation!!!

        int k = 0;
        while ((k = filter.read()) != -1) {
            System.out.print((char) k);
        }

        fis.close();
        filter.close();
    }
}
