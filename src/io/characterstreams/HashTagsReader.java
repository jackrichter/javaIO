package io.characterstreams;

import java.io.*;

/// ***Example using a FilterReader to parse hashtags from a stream of characters***
public class HashTagsReader extends FilterReader {

    public HashTagsReader(Reader in) {
        super(new BufferedReader(in));
    }

    public String readHashTag() throws IOException {
        String hashTag = "";
        int charRead = 0;
        while ((charRead = in.read()) != -1) {
            if ((char) charRead == '#') {
                hashTag += (char) charRead;
                while ((charRead = in.read()) != -1
                        && (char) charRead != ' '
                        && (char) charRead != '\n'
                        && (char) charRead != '('
                        && (char) charRead != ')'
                        && (char) charRead != ','
                        && (char) charRead != '.'
                        && (char) charRead != '"') {
                    hashTag += (char) charRead;
                }
                return hashTag;
            }
        }

        return null;
    }

    static void main(String[] args) throws IOException {

        FileReader fileReader = new FileReader("D:/Udemy9/JavaIO-NIO-NIO2/MyCharDocs/PopularHashtags.txt");
        HashTagsReader hsr = new HashTagsReader((fileReader));

        String hashTag = "";
        while ((hashTag = hsr.readHashTag()) != null) {
            System.out.println(hashTag);
        }

        fileReader.close();
    }
}
