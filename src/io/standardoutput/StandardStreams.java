package io.standardoutput;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;

/// # ***Demonstrates standard output and standard error led to a file***
public class StandardStreams {

    static void main(String[] args) throws IOException {

        System.setOut(new PrintStream(new FileOutputStream("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/standardOutputToFile.txt")));
        System.setErr(new PrintStream(new FileOutputStream("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/standardErrorToFile.txt")));

        System.out.println("Hello There");
        System.out.println("This is standard out");

        System.err.println("This is standard error");
    }
}
