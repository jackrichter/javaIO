package io.bytestreams;

import java.io.*;

public class FileInputAndOutputStreamsExample {

    static void main(String[] args) throws IOException {

        File file = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/DataFile.txt");
        FileInputStream in = new FileInputStream(file);
        FileOutputStream out = new FileOutputStream("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/MyFile2.txt");

        System.out.println(file.exists());

        // One byte at the time
//        int data = in.read();
//        while(data != -1){
//            out.write(data);
//            data = in.read();
//        }

        byte[] array = new byte[1024];
        int len;
        while ((len = in.read(array)) != -1) {
//            out.write(array);
            out.write(array, 0, len);
        }

        in.close();
        out.close();
    }
}
