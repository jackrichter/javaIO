package io.bytestreams;

import java.io.*;

public class MyFilterOutputStream {

    static void main(String[] args) throws IOException {

        File data = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/file1.txt");
        FileOutputStream fos = new FileOutputStream(data);
        FilterOutputStream filter = new BufferedOutputStream(fos);// Because FilterOutputStream is protected, we have to use a subclass as the implementation!!!

        String str = "We are learning Java IO classes";
        byte[] bytes = str.getBytes();

        filter.write(bytes);

        filter.flush();
        filter.close();
        fos.close();
    }
}
