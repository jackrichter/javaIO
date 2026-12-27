package io.characterstreams;

import java.io.IOException;
import java.io.Writer;

class MyWriter extends Writer {

    static void main(String[] args) throws IOException {
        MyWriter writer = new MyWriter();
        writer.write("Hello, World!");
        writer.write("Hello, World!", 7, 6);
    }

    @Override
    public void write(String str) throws IOException {
        System.out.println(str);
    }

    @Override
    public void write(char[] cbuf, int off, int len) throws IOException {
        String str = new String(cbuf);
        String subStr = str.substring(off, off + len);
        System.out.println(subStr);
    }

    @Override
    public void flush() throws IOException {}

    @Override
    public void close() throws IOException {}
}
