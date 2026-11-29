package io.bytestreams;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

public class PrintStreamDemo {

    static void main(String[] args) throws IOException {
        FileOutputStream outputStream = new FileOutputStream("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/file.txt");
        PrintStream printStream = new PrintStream(outputStream, true);

        printStream.print("String data using print stream");
        printStream.print((int)123);
        printStream.print((float)123.456);

        printStream.close();
    }
}
