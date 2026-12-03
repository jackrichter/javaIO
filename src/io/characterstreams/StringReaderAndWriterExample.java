package io.characterstreams;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;

public class StringReaderAndWriterExample {

    static void main(String[] args) {

        String message = "How much wood would a woodchuck chuck if a woodchuck could chuck wood?\n"
                + "A woodchuck would chuck as much wood as a woodchuck\n"
                + "could chuck if a woodchuck could chuck wood.";

        StringReader in = new StringReader(message);
        StringWriter out = new StringWriter();

        char[] buffer = new char[message.length() - 1];
        try {
            int count;
            while ((count = in.read(buffer)) != -1)
                out.write(buffer, 0, count);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println(out.toString());

        /**
         * Attn. No need to close the reader and writer because no resources are allocated.
         */
    }
}
