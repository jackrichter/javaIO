package io.externalization.externalization;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ExternalizationDemo {

    private static final String FILE_NAME = "D:/Udemy9/JavaIO-NIO-NIO2/MySerializedObjects/subtitles.bin";

    static void main(String[] args) throws IOException, ClassNotFoundException {

        Subtitles subs = new Subtitles();
        subs.setEngSub("DEMO ENGLISH SUBTITLES");

        serialize(subs, FILE_NAME);

        Path path = Paths.get(FILE_NAME);
        System.out.println("Size of file -- " + Files.size(path));

        Subtitles sub = (Subtitles) deserialize(FILE_NAME);
        System.out.println(sub);
    }

    private static void serialize(Subtitles sub, String fileName) throws IOException {

        FileOutputStream fos = new FileOutputStream(fileName);

        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(sub);

        oos.flush();
        oos.close();

    }

    private static Object deserialize(String fileName) throws IOException, ClassNotFoundException {

        FileInputStream fis = new FileInputStream(fileName);

        ObjectInputStream ois = new ObjectInputStream(fis);

        Object obj = ois.readObject();

        ois.close();
        return obj;
    }
}
