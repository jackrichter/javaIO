package io.bytestreams;

import java.io.*;

public class PipedStreamsExample {

    static void main(String[] args) throws IOException {
        // write ---> read

        File inFile = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/MyFile2.txt");
        File outFile = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/outfile.bin");
        outFile.createNewFile();
        FileInputStream fis = new FileInputStream(inFile);
        FileOutputStream fos = new FileOutputStream(outFile);

        PipedInputStream pin = new PipedInputStream();
        PipedOutputStream pos = new PipedOutputStream(pin);

        Runnable writeToPipe = () -> {
        int read = 0;
        int count = 0;
            try (fis; pos) {
                while ((read = fis.read()) != -1) {

                    if (count == 500) {
                        System.out.println("500 bytes processed");
                    }

                    pos.write(read);
                    System.out.println("Supplied byte: " + read);
                    count++;
                }
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                try {
                    fis.close();
                    pos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };

        Runnable readFromPipe = () -> {
            int read = 0;
            try (pin; fos) {
                while ((read = pin.read()) != -1) {
                    // Process the bytes
                    Thread.sleep(5);
                    System.out.println("Processed byte: " + read);
                    fos.write(read);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
        };

        new Thread(writeToPipe).start();
        new Thread(readFromPipe).start();
    }
}
