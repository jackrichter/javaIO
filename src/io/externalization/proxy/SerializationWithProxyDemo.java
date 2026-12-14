package io.externalization.proxy;

import io.objectstreams.Player;
import io.objectstreams.User;

import java.io.*;

/// # ***Object Serialization And Deserialization Example***
public class SerializationWithProxyDemo {

    static void main(String[] args) throws IOException, ClassNotFoundException {
       Player2 p1 = new Player2();
       User2 u1 = new User2(101L, "Thanos", "xyz");
       p1.setLevel(55);
       p1.setPoints(345657);
       p1.setUserDetails(u1);


        serialize(p1, "D:/Udemy9/JavaIO-NIO-NIO2/MySerializedObjects/playerInfo.bin");

        Player2 p2 = (Player2) deserialize("D:/Udemy9/JavaIO-NIO-NIO2/MySerializedObjects/playerInfo.bin");
        System.out.println(p2);
    }

    private static void serialize(Player2 p1, String fileName) throws IOException {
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
