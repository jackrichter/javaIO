package io.datastreams;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MyDataInputStream {

    private DataInputStream dis;

    public MyDataInputStream(String file) throws IOException {
        dis = new DataInputStream(new FileInputStream(file));
    }

    public List<Student> readAll() throws IOException {
        List<Student> returnedList = new ArrayList<>();

        try {
            while (true) {
                Student student = new Student();
                student.setName(dis.readUTF());
                student.setAge(dis.readInt());
                student.setGender(dis.readChar());
                student.setGrade(dis.readFloat());
                returnedList.add(student);
            }
        } catch (EOFException e) {
           // Breaks the loop when EOF is reached
        }
        dis.close();

        return returnedList;
    }

    static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("Please provide a file name.");
            System.exit(0);
        }

        try {
            MyDataInputStream dis = new MyDataInputStream(args[0]);
            List<Student> students = dis.readAll();
            System.out.println(students);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
