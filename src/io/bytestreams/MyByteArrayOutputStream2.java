package io.bytestreams;

import java.io.ByteArrayOutputStream;

public class MyByteArrayOutputStream2 {

    static void main(String[] args) {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        for (int i = 0; i < 10; i++) {
            baos.write((byte) (Math.random() * 100));
        }
        byte[] byteArray = baos.toByteArray();

        for (byte b : byteArray) {
            System.out.print(b + " ");
        }
        baos.reset();       // OBS! Important!

        baos.write(byteArray, 4, 4);

        System.out.println();
        for (byte b : baos.toByteArray()) {     // OBS! The ByteArrayOutputStream's internal array is the one manipulated!
            System.out.print(b + " ");
        }
    }
}
