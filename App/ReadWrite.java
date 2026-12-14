package App;

import java.io.*;
import java.util.Scanner;

public class ReadWrite {

    public static void main(String[] args) {
        // Writing a file
        try {
            FileWriter file = new FileWriter("student.txt");
            file.write("Hello");
            file.close();

        } catch (IOException e) {
            System.out.println("Error while writing a file " + e.getMessage());
        }

        // Reading a file

        try {
            File file = new File("student.txt");
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }

            // console.log(data)

            reader.close();

        } catch (IOException e) {
            System.out.println("Error while reading a file " + e.getMessage());

        }

    }
}
