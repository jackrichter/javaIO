package io.nio;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/// # ***Read and Write data using NIO Channel and Buffer***
public class ChannelAndBufferReadWriteDemo {

    static void main(String[] args) throws IOException {

        ByteBuffer buffer = ByteBuffer.allocate(1024);
        buffer.putInt(12);  // 4 bytes
        buffer.putInt(13);  // 4 bytes   <-- cursor is here

        System.out.println("Cursor pos in the buffer: " + buffer.position());
        System.out.println("The limit pos in the buffer: " + buffer.limit());

        buffer.flip();      // Reset the cursor to 0 and the limit to the previous current position (8)!!!

        System.out.println("Cursor pos in the buffer after flip: " + buffer.position());
        System.out.println("The limit pos in the buffer after flip: " + buffer.limit());

        Path path = Path.of("D:/Udemy9/JavaIO-NIO-NIO2/MyNioFiles/demo.bin");

        try (FileChannel writeChannel =
                     FileChannel.open(path, StandardOpenOption.CREATE, StandardOpenOption.WRITE);
             FileChannel readChannel = FileChannel.open(path, StandardOpenOption.READ)) {

            // write
            writeChannel.write(buffer);

            // read
            buffer.clear();
            readChannel.read(buffer);

            // We need to flip the buffer to read the data
            buffer.flip();

//            IntBuffer intBuffer = buffer.asIntBuffer();

            while (buffer.hasRemaining()) {
                System.out.println(buffer.getInt());
            }
        }
    }
}
