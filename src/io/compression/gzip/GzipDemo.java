package io.compression.gzip;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/// # ***Gzip is intended for compression of single files***
public class GzipDemo {

    private static String FILE_TO_COMPRESS = "D:/Udemy9/JavaIO-NIO-NIO2/MyVideoFiles/video.mov";
    private static String COMPRESSED_FILE = "D:/Udemy9/JavaIO-NIO-NIO2/MyVideoFiles/video.gz";
    private static String DECOMPRESSED_FILE = "D:/Udemy9/JavaIO-NIO-NIO2/MyVideoFiles/video2.mov";

    static void main(String[] args) throws IOException {

        System.out.println("Original size: " + Files.size(Paths.get(FILE_TO_COMPRESS)));

        compressFile();
        decompressFile();
    }

    private static void compressFile() throws IOException {

        byte[] buffer = new byte[1024];
        try{
            FileInputStream fis = new FileInputStream(FILE_TO_COMPRESS);
            GZIPOutputStream gos = new GZIPOutputStream(new FileOutputStream(COMPRESSED_FILE));

            int size = 0;
            while ((size = fis.read(buffer)) != -1) {
                gos.write(buffer, 0, size);
            }

            fis.close();
            gos.finish();
            gos.close();

            System.out.println("Compressed size: " + Files.size(Paths.get(COMPRESSED_FILE)));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void decompressFile() throws IOException {

        File file = new File(DECOMPRESSED_FILE);
        file.createNewFile();

        byte[] buffer = new byte[1024];
        try (GZIPInputStream gis = new GZIPInputStream(new FileInputStream(COMPRESSED_FILE));
            FileOutputStream fos = new FileOutputStream(DECOMPRESSED_FILE)) {

            int size = 0;
            while ((size = gis.read(buffer)) != -1) {
                fos.write(buffer, 0, size);
            }

            System.out.println("Decompressed file size: " + Files.size(Paths.get(DECOMPRESSED_FILE)));
        }
    }
}
