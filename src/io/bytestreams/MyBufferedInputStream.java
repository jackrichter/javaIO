package io.bytestreams;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class MyBufferedInputStream {

    static void main(String[] args) {

        File file = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/test.txt");
        FileInputStream fis = null;
        BufferedInputStream bis = null;

        try {
            fis = new FileInputStream(file);
            bis = new BufferedInputStream(fis);

            while (bis.available() > 0) {
                int data = bis.read();
                System.out.print((char) data);
            }

        } catch (IOException e) {
            System.out.println("An error occurred while opening the file. " + e);
        } finally {
            try {
                if (bis != null && fis != null) {
                    bis.close();
                    fis.close();
                }
            } catch (IOException e) {
                System.out.println("An error occurred while closing the streams. " + e);
            }
        }
    }
}
