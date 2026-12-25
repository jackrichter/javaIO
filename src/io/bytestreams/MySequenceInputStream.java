package io.bytestreams;

import java.io.*;
import java.util.Vector;

public class MySequenceInputStream {

    static void main(String[] args) throws IOException {

        FileInputStream fis1 = new FileInputStream("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/file1.txt");
        FileInputStream fis2 = new FileInputStream("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/file2.txt");
        FileInputStream fis3 = new FileInputStream("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/file3.txt");
        FileOutputStream fos = new FileOutputStream("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/file4.txt");

        Vector<InputStream> v = new Vector<>();
        v.add(fis1);
        v.add(fis2);
        v.add(fis3);

        SequenceInputStream sis = new SequenceInputStream(v.elements());

        byte[] buffer = new byte[1024];
        int i;
        try (fis1; fis2; fis3; fos; sis) {
            while ((i = sis.read(buffer)) != -1) {
                fos.write(buffer, 0, i);
            }
        }
    }
}
