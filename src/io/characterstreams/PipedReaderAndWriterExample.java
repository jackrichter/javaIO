package io.characterstreams;

import java.io.*;

/// ***Pipes are created separately and then connected through the PipedWriter's constructor***\
/// ***(same for byte pipes)***\
/// ***They should be executed in two different threads, one in to the pipe, and one out of the pipe***
public class PipedReaderAndWriterExample {

    static void main(String[] args) throws IOException {
        File inFile = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyCharDocs/BookContent.txt");
        File outFile = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyCharDocs/OutFile.txt");
        outFile.createNewFile();

        FileReader fileReader = new FileReader(inFile);
        FileWriter fileWriter = new FileWriter(outFile);

        PipedReader pipedReader = new PipedReader();
        PipedWriter pipedWriter = new PipedWriter(pipedReader);// Create a PipedWriter that is connected to the PipedReader!

        Runnable writeToPipeThread = () -> {    // Read from the in-File and write to the Pipe!
            try (fileReader; pipedWriter) {
                int read = 0;
                int count = 0;
                while ((read = fileReader.read()) != -1) {

                    if (count == 100) {
                        System.out.println();
                        System.out.println("100 characters written to the queue");
                    }

                    pipedWriter.write(read);
//                    System.out.print((char) read);
                    count++;
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        };

        Runnable readFromPipeThread = () -> {   // Read from the Pipe and write to the out-File!
            try (pipedReader; fileWriter) {
                int read = 0;
                while ((read = pipedReader.read()) != -1) {
                    System.out.print((char) read);
                    Thread.sleep(10);
                    fileWriter.write(read);
                }
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        };

        new Thread(writeToPipeThread).start();
        new Thread(readFromPipeThread).start();
    }
}
