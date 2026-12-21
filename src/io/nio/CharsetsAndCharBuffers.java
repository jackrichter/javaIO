package io.nio;

import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class CharsetsAndCharBuffers {

    static void main(String[] args) {

        // A Sanskrit Shloka
        String string = "कर्मण्येवाधिकारस्ते, मा फलेषु कदाचन: । मा कर्मफलहेतुर्भूर्मा ते सङ्गोऽस्त्वकर्मणि ॥";

        // We use a CharBuffer to store the characters of the string
        CharBuffer charBuffer = CharBuffer.allocate(1024);
        charBuffer.put(string);
        charBuffer.flip();      // Sets the CURSOR to the beginning and the LIMIT to the last inserted item

        // We need to convert the CharBuffer to a ByteBuffer for communication with a Channel,
        // and we need a Charset to perform the encoding (UTF_8)
        Charset utf8 = StandardCharsets.UTF_8;
        ByteBuffer byteBuffer = utf8.encode(charBuffer);

        // Write this buffer out on a Channel
        Path path = Paths.get("D:/Udemy9/JavaIO-NIO-NIO2/MyNioFiles/Shloka.txt");
        try (FileChannel fileChannel =
                     FileChannel.open(path, StandardOpenOption.CREATE, StandardOpenOption.WRITE)) {

            fileChannel.write(byteBuffer);

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Reading operation
        try (FileChannel fileChannel = FileChannel.open(path, StandardOpenOption.READ)) {

            byteBuffer.clear();
            fileChannel.read(byteBuffer);
            byteBuffer.flip();

            // Decoding (using the same Charset!), and back to a CharBuffer
            CharBuffer decodedBuffer = utf8.decode(byteBuffer);
            StringBuffer textBuffer = new StringBuffer();
            try {
                while (true) {
                    textBuffer.append(decodedBuffer.get());
                }
            } catch (BufferUnderflowException e) {
                // ATTN: When the buffer is empty, the get() method throws a BufferUnderflowException,
                // witch will cause the while loop to exit!!!
            }
            System.out.println(textBuffer);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
