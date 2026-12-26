package io.bytestreams;

import java.io.ByteArrayInputStream;

public class MyByteArrayInputStream2 {

    static void main(String[] args) {

        byte[] buf = {1,2,3,4,5,6,7,8,9};
        byte[] resultBuf = new byte[6];

        ByteArrayInputStream bais = new ByteArrayInputStream(buf);

        bais.read(resultBuf, 2, 4);     // Stores data from the second index in resultBuf!

        for (int i = 0; i < resultBuf.length; i++) {
            int nr = resultBuf[i];
            if(nr == 0) {
                System.out.print("null ");
            } else {
                System.out.print(nr + " ");
            }
        }
    }
}
