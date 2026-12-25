package io.bytestreams;

import java.io.*;

public class MyBufferedOutputStream {

    static void main(String[] args) {

        File file = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/test.txt");
        byte[] data = "Merit Class".getBytes();

        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(file));
             BufferedInputStream bis = new BufferedInputStream(new FileInputStream(file))) {
            bos.write(data);
            bos.flush();

            StringBuffer buff = new StringBuffer();
            while (bis.available() > 0) {
                buff.append((char) bis.read());
            }
            System.out.println(buff);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
