package io.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;

/// # ***The Client to connect to the ServerSocketChannel server created in the Selector demo class and send messages.***
public class ClientCode {

    static void main(String[] args) throws IOException {

        // Create and open a SocketChannel on the localhost
        InetSocketAddress socketAddress = new InetSocketAddress("127.0.0.1", 12345);
        SocketChannel socketChannel = SocketChannel.open(socketAddress);

        // Get the Socket from the channel
        Socket socket = socketChannel.socket();

        // Write content through the channel to the socket
        CharBuffer charBuffer = CharBuffer.allocate(1024);
        charBuffer.put("Hey this is the content");

        // ATTN: We can ONLY write a ByteBuffer to a SocketChannel!!!
        charBuffer.flip();      // Always set the cursor to the beginning and the limit to the end of content!!!

        // ATTN: Encode (UTF-8), and thus getting the ByteBuffer, before writing!!!
        ByteBuffer encodedByteBuffer = StandardCharsets.UTF_8.encode(charBuffer);

        socketChannel.write(encodedByteBuffer);
        socketChannel.close();
    }
}
