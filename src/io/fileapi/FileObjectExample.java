package io.fileapi;

import java.io.File;
import java.io.IOException;

public class FileObjectExample {

    static void main(String[] args) throws IOException {

        // Files
        File file1 = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyFile.txt");  // Notice that we use "/"!
        System.out.println(file1.exists());

        // Create file
        file1.createNewFile();
        System.out.println(file1.exists());

        // Directories
        File dir1 = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments");
        dir1.mkdir();
        System.out.println(dir1.exists());

//        File file2 = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/MyFile2.txt");
        File file2 = new File(dir1, "MyFile2.txt");
        file2.createNewFile();

//        File dir2 = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/PersonalStuff");
        File dir2 = new File(dir1, "PersonalStuff");
        dir2.mkdir();

//        File dir3 = new File("D:/Udemy9/JavaIO-NIO-NIO2/MyDocuments/WorkDocuments");
        File dir3 = new File(dir1, "WorkDocuments");
        dir3.mkdir();

        // List of files in a directory. We get all directories and files in the parent directory
        String[] files = dir1.list();
        int numOfDirs = 0;
        int numOfFiles = 0;

        for (String name: files) {
//            if (new File(dir1, name).isFile()) {    // Check files only. Not directories
//                System.out.println(name);
//                numOfFiles++;
//            }
            if(new File(dir1, name).isDirectory() ) {      // Check directories (under MyDocuments) and files
//                System.out.println(name);
                numOfDirs++;
            } else {
                numOfFiles++;
            }
        }

        System.out.println("Number of files: " + numOfFiles);
        System.out.println("Number of directories: " + numOfDirs);

        // File length in bytes
        long length = file1.length();
        System.out.println("File1 length in bytes: " + length);

        // Relative path, Absolute path, Canonical path
        System.out.println("Relative path: " + file1.getPath());
        System.out.println("Absolute path: " + file1.getAbsolutePath());
        System.out.println("Canonical path: " + file1.getCanonicalPath());

        // Get Parent
        System.out.println("Parent for file2: " + file2.getParent());
        System.out.println("Parent for dir2: " + dir2.getParent());
        System.out.println("Parent for dir3: " + dir3.getParent());
        System.out.println("Parent for dir1: " + dir1.getParent());
        System.out.println("Parent for file1: " + file1.getParent());
    }
}
