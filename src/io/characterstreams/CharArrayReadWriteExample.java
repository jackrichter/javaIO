package io.characterstreams;

import java.io.CharArrayReader;
import java.io.CharArrayWriter;
import java.io.IOException;

public class CharArrayReadWriteExample {

    static void main(String[] args) throws IOException {

        String message = "How much wood would a woodchuck chuck if a woodchuck could chuck wood?\n"
                + "A woodchuck would chuck as much wood as a woodchuck\n"
                + "could chuck if a woodchuck could chuck wood";

        char[] charArray = message.toCharArray();

        CharArrayReader input = new CharArrayReader(charArray);
        CharArrayWriter output = new CharArrayWriter();

        // Best result (correct output):
        int data;
        while ((data = input.read()) != -1) {
            output.write(data);
        }

        // With a char[] buffer we get "leftovers" in the output:
//        char[] buffer = new char[5];
//        while ((input.read(buffer)) != -1) {
//            output.write(buffer);
//        }

        char[] result = output.toCharArray();

        System.out.println(result.length);
        System.out.println(result);

        input.close();
        output.close();
    }
}
