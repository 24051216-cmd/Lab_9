import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class FileHandling3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first binary file name: ");
        String file1 = scanner.nextLine();

        System.out.print("Enter second binary file name: ");
        String file2 = scanner.nextLine();

        try (FileInputStream fis1 = new FileInputStream(file1);
             FileInputStream fis2 = new FileInputStream(file2)) {

            int byte1, byte2;
            int position = 0;
            boolean areEqual = true;

            while (true) {
                byte1 = fis1.read();
                byte2 = fis2.read();

                // If both reach end of file
                if (byte1 == -1 && byte2 == -1) {
                    break;
                }

                // If bytes differ (including when one file ends earlier)
                if (byte1 != byte2) {
                    areEqual = false;
                    System.out.println("Two files are not equal: byte position at which two files differ is " + position);
                    break;
                }

                position++;
            }

            if (areEqual) {
                System.out.println("Two files are equal");
            }

        } catch (IOException e) {
            System.out.println("Error reading files: " + e.getMessage());
        }

        scanner.close();
    }
}