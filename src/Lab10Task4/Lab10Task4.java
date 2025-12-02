package Lab10Task4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class Task4 {
    public static void main(String[] args) {

        try (
                FileReader fr = new FileReader("studentsEN.txt");
                BufferedReader br = new BufferedReader(fr);
                FileWriter fw = new FileWriter("studentsENwith5.txt")
        ) {

            String line;

            while ((line = br.readLine()) != null) {

                // Split line: surname name score
                String[] parts = line.split("\\s+");

                String surname = parts[0];
                String name = parts[1];
                String score = parts[2];

                if (score.equals("5")) {
                    fw.write(surname + " " + name + " " + score + "\n");
                }
            }

            System.out.println("File created: studentsENwith5.txt");

        } catch (IOException e) {
            System.out.println("An error occurred while reading or writing the file.");
        }
    }
}
