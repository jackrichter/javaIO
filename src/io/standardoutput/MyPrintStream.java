package io.standardoutput;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Path;
import java.nio.file.Paths;

public class MyPrintStream {

    static void main(String[] args) throws IOException {

        Path path = Paths.get("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/file1.txt");
        FileOutputStream fos = new FileOutputStream(path.toFile());
        PrintStream ps = new PrintStream(fos);

        ps.println(1900);
        ps.println("Hello Java");
        ps.println("Welcome to Java");

        ps.close();
        fos.close();
    }
}
