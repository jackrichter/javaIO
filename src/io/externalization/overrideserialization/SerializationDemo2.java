package io.externalization.overrideserialization;

import io.objectstreams.Player;
import io.objectstreams.User;

import java.io.*;

/// # ***Object Serialization And Deserialization Example***
public class SerializationDemo2 {

    static void main(String[] args) throws IOException, ClassNotFoundException {
        Player1 p1 = new Player1();
        User1 u1 = new User1(101L, "Thanos", "xyz");
        p1.setLevel(55);
        p1.setUsername("Thanos");
        p1.setPoints(345657);
        p1.setUserDetails(u1);


        serialize(p1, "D:/Udemy9/JavaIO-NIO-NIO2/MySerializedObjects/playerInfo.bin");

        Player1 p2 = (Player1) deserialize("D:/Udemy9/JavaIO-NIO-NIO2/MySerializedObjects/playerInfo.bin");
        System.out.println(p2);
    }

    private static void serialize(Player1 p1, String fileName) throws IOException {
        FileOutputStream fos = new FileOutputStream(fileName);
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        oos.writeObject(p1);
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
