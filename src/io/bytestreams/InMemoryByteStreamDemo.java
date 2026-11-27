package io.bytestreams;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class InMemoryByteStreamDemo {

    static void main(String[] args) throws IOException {
        String message = "Let's learn about In-memory Streams";
        byte[] source = message.getBytes();

        ByteArrayInputStream in = new ByteArrayInputStream(source);
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        byte[] buffer = new byte[3];
        int numBytesRead = 0;
//        int count = 0;

        while ((numBytesRead = in.read(buffer)) != -1) {
            out.write(buffer);
//            System.out.println(numBytesRead);
//            for (byte b : buffer) {
//                System.out.println(b);
//            }
//
//            // Reset operation. 2 = number of rounds of 3 bytes read. Reset afte 2 * 3 = 6 bytes
//            if (count == 2) {
//                in.reset();
//            }
//            count++;
        }

        in.close();

        byte[] result = out.toByteArray();
        for (byte b : result) {
            System.out.println(b);
        }

        out.close();
    }
}
