package io.externalization.overrideserialization;

import java.io.*;

public class User1 implements Serializable {

    @Serial
    private static final long serialVersionUID = 7928371901797490312L;

    private Long userId;
    private String username;
    private transient String password;      // Does not serialize this field

    public User1(Long userId, String username, String password) {
        super();
        this.userId = userId;
        this.username = username;
        this.password = password;
    }

    /// ***To override serialization we implement write and readObject as private methods(important!)***
    private void writeObject(ObjectOutputStream oos) throws IOException {

        oos.defaultWriteObject();           // Need to call this method to serialize non-transient fields
        oos.writeUTF(username + "047"); // Just an example
        oos.writeUTF("Some encryption" + password);
    }

    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {

        // The default reading must be done first
        ois.defaultReadObject();

        // The customized fields MUST be read in the same order as written!
        username = ois.readUTF();
        String pass = ois.readUTF();
        password = pass.substring(15);
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
