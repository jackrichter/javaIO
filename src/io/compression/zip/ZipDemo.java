package io.compression.zip;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.IntStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/// # ***Zip is intended for multiple files in an archive directory***
public class ZipDemo {

    private static String ARCHIVE_FOLDER = "D:/Udemy9/JavaIO-NIO-NIO2/MyArchiveFiles/archive.zip";

    static void main(String[] args) throws IOException {
        writeToArchive();

        System.out.println("The archive folder size: " + Files.size(Paths.get(ARCHIVE_FOLDER)));
        
        readFromArchive();
    }

    private static void readFromArchive() {

        try (InputStream is = new FileInputStream(ARCHIVE_FOLDER);
             ZipInputStream zis = new ZipInputStream(is);
             DataInputStream dis = new DataInputStream(zis)) {

            ZipEntry nextEntry = zis.getNextEntry();

            while (nextEntry != null) {
                if (nextEntry.isDirectory()) {
                    System.out.println("Reading: " + nextEntry);
                } else {
                    byte[] bytes = dis.readAllBytes();
                    System.out.println(new String(bytes));
                }
                nextEntry = zis.getNextEntry();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void writeToArchive() {

        try (OutputStream os = new FileOutputStream(ARCHIVE_FOLDER);
             ZipOutputStream zos = new ZipOutputStream(os);
             DataOutputStream dos = new DataOutputStream(zos)) {

            ZipEntry dirEntry = new ZipEntry("Binfiles/");
            zos.putNextEntry(dirEntry);

            ZipEntry fileEntry = new ZipEntry("Binfiles/LineCount.bin");
            zos.putNextEntry(fileEntry);

            IntStream.range(0, 100).forEach(i -> {
                try {
                    dos.writeUTF("This is line number: " + (i + 1));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

            ZipEntry dirEntry1 = new ZipEntry("Textfiles/");
            zos.putNextEntry(dirEntry1);

            ZipEntry fileEntry1 = new ZipEntry("Textfiles/MyFile.txt");
            zos.putNextEntry(fileEntry1);

            dos.write("This file is to be archived.".getBytes(StandardCharsets.UTF_8));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
