import java.io.*;
import java.util.Scanner;

public class FileHandling2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter source file name : ");
            String source = sc.nextLine();

            System.out.print("Enter destination file name : ");
            String dest = sc.nextLine();

            FileReader fr = new FileReader(source);
            FileWriter fw = new FileWriter(dest + ".txt");

            int ch;
            while ((ch = fr.read()) != -1) {
                fw.write(ch);
            }

            fr.close();
            fw.close();


            FileInputStream fis = new FileInputStream(source);
            FileOutputStream fos = new FileOutputStream("byte_" + dest + ".txt");

            int b;
            while ((b = fis.read()) != -1) {
                fos.write(b);
            }

            fis.close();
            fos.close();

            System.out.println("File Copied Successfully.");

        } catch (FileNotFoundException e) {
            System.out.println("Source file not found. Please check the file name and location.");
        } catch (IOException e) {
            System.out.println("An error occurred while copying the file: " + e.getMessage());
        }

        sc.close();
    }
}