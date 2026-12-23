package io.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.util.Set;

/// # ***A socket server that listens for incoming connections and echoes back the received messages.***
public class SelectorsAndSocketsWithChannels {

    static void main(String[] args) throws IOException {

        // Create a non-blocking Server Socket Channel
        ServerSocketChannel serverSocketChannel = ServerSocketChannel.open();
        serverSocketChannel.configureBlocking(false);

        // Get the socket from the ServerSocketChannel and bind it to a port
        ServerSocket socket = serverSocketChannel.socket();
        socket.bind(new InetSocketAddress(12345));

        // Register the ServerSocketChannel with a Selector to get it to handle emitted events
        Selector selector = Selector.open();
        serverSocketChannel.register(selector, SelectionKey.OP_ACCEPT);

        // Listen to the events coming from the channel (or other channels)
        while (true) {
            System.out.println("Waiting for events...");
            int select = selector.select();      // Select the keys associated with the events. This is a blocking call
            System.out.println("Event: " + select);     // The event number

            Set<SelectionKey> keys = selector.selectedKeys();
            for (SelectionKey key : keys) {
                if ((key.readyOps() & SelectionKey.OP_ACCEPT) == SelectionKey.OP_ACCEPT) {
                    // Accept the connection
                    ServerSocketChannel channel = (ServerSocketChannel) key.channel();
                    SocketChannel socketChannel = channel.accept();

                    // Register the socket channel with the Selector for a read event (non-blocking)
                    socketChannel.configureBlocking(false);
                    socketChannel.register(selector, SelectionKey.OP_READ);

                    // The OP_ACCEPT key (<==> event) is no longer needed
                    keys.remove(key);
                } else if ((key.readyOps() & SelectionKey.OP_READ) == SelectionKey.OP_READ) {
                    System.out.println("Reading from connection:");

                    // Get back the SocketChannel and invoke Read on it and perform it
                    SocketChannel channel = (SocketChannel) key.channel();
                    ByteBuffer buff = ByteBuffer.allocate(1024);
                    channel.read(buff);

                    // Decode the text we get back using UTF-8
                    buff.flip();
                    CharBuffer decodedBuff = StandardCharsets.UTF_8.decode(buff);

                    System.out.println(new String(decodedBuff.array()));

                    buff.clear();
                    key.cancel();
                    keys.remove(key);
                    channel.close();
                }
            }
        }
    }
}
