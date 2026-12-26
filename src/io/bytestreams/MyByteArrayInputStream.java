package io.bytestreams;

import java.io.ByteArrayInputStream;
import java.util.Random;

public class MyByteArrayInputStream {

    static void main(String[] args) {
        byte[] buff = new byte[10];
        Random rnd = new Random();

        for (int i = 0; i < buff.length; i++) {
            buff[i] = (byte) rnd.nextInt();
        }

        ByteArrayInputStream bais = new ByteArrayInputStream(buff);

        int i = 0;
        while ((i = bais.read()) != -1) {
            System.out.print((i + " "));
        }
    }
}
