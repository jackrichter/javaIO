package io.datastreams;

import java.io.*;

public class RandomAccessExample {

    static void main(String[] args) throws IOException {
        File file = new File("D:\\Udemy9\\JavaIO-NIO-NIO2\\MyDataDocs\\Codes.dat");
        FileOutputStream fos = new FileOutputStream(file);
        DataOutputStream dos = new DataOutputStream(fos);

        int[] codes = {3, 67, 89, 243, 90, 97, 45};
        for (int i = 0; i < codes.length; i++) {
            dos.writeInt(codes[i]);
        }

        dos.close();

        // Some time later we want to write some more data -> Random Access
        RandomAccessFile raf = new RandomAccessFile(file, "rw");

        System.out.println("The FilePointer points to position: " + raf.getFilePointer());
        System.out.println("------------");
        raf.seek(4);    // Move to the second position, jumping 4 bytes (int)
        raf.writeInt(91);   // write new value in the second position

        raf.seek(5 * 4); // Move to the sixth position
//        raf.skipBytes(3 * 4);   // Alt: We are the ints (3) away from the sixth position
        raf.writeInt(92);

        // Alt1: Read the updated file using DataInputStream
        DataInputStream dis = new DataInputStream(new BufferedInputStream(new FileInputStream(file)));  // Use Decorations!
        System.out.println("Using DataInputStream:");
        try {
            while (true) {
                System.out.println(dis.readInt());
            }
        } catch (EOFException e) {}

        dis.close();

        // Alt2: Read the updated file using RandomAccessFile
        System.out.println("Using RandomAccessFile:");
        raf.seek(0);    // Reset the file pointer to the beginning
        try {
            while (true) {
            System.out.println(raf.readInt());
            }
        } catch (EOFException e) {}

        raf.close();

    }
}
