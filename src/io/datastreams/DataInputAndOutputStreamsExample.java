package io.datastreams;

import java.io.*;

public class DataInputAndOutputStreamsExample {

    static void main(String[] args) throws IOException {
        File file = new File("D:\\Udemy9\\JavaIO-NIO-NIO2\\MyDataDocs\\Bucket.txt");
        FileOutputStream fos = new FileOutputStream(file);
        DataOutputStream dos = new DataOutputStream(fos);

        String[] items = {"Coffee", "Shoes", "Detergent"};
        double[] prices = {25, 300, 50};

        // S.No, item, price
        for (int i = 0; i < items.length; i++) {
            dos.writeLong(i + 1);    // S.No.
            dos.writeUTF(items[i]);     // Item
            dos.writeDouble(prices[i]); // Price
        }

//        System.out.println(file.exists());
        dos.close();        // Flushes the data to the file

        // Calc tot
        FileInputStream fis = new FileInputStream(file);
        DataInputStream dis = new DataInputStream(fis);     // Decorator

        long sNo;
        String item;
        double price;
        double total = 0;

        try {
            while (true) {
                sNo = dis.readLong();
                item = dis.readUTF();
                price = dis.readDouble();

                System.out.format("S.No: %d. You ordered %s" + " at a cost of %.2f$\n", sNo, item, price);
                total += price;
            }
        } catch (EOFException e) {
            // End of file reached and this exception is thrown when there is no more data to read
        }

        dis.close();
        System.out.format("Total cost is %.2f$\n", total);
    }
}
