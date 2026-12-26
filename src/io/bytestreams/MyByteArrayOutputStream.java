package io.bytestreams;

import java.io.ByteArrayOutputStream;

public class MyByteArrayOutputStream {

    static void main(String[] args) {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        for (int i = 0; i < 10; i++) {
            baos.write((byte) (Math.random() * 100));
        }
        byte[] bytes = baos.toByteArray();

        for (byte b : bytes) {
            System.out.print(b + " ");
        }
    }
}
