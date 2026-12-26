package io.datastreams;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class MyDataOutputStream {

    private DataOutputStream dos;

    public MyDataOutputStream(String file) throws IOException {
        this.dos = new DataOutputStream(new FileOutputStream(file));
    }

    public void write(Student student) throws IOException {
        dos.writeUTF(student.getName());
        dos.writeInt(student.getAge());
        dos.writeChar(student.getGender());
        dos.writeFloat(student.getGrade());
        dos.flush();

    }

    public void save() throws IOException {
        dos.close();        // Save and release resources
    }

    static void main(String[] args) throws IOException {

        if (args.length < 1) {
            System.out.println("Please provide a file name.");
            System.exit(0);
        }
        List<Student> students = List.of(new Student("John", 20, 'M', 3.5f), new Student("Jane", 22, 'F', 3.8f)
        ,new Student("Bob", 21, 'M', 3.2f), new Student("Alice", 23, 'F', 3.9f));

        try {
            MyDataOutputStream mDos = new MyDataOutputStream(args[0]);

            for (Student student : students) {
                mDos.write(student);
            }
            mDos.save();

        } catch (IOException e) {
            e.printStackTrace();
        }


    }
}
