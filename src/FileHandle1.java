import java.io.*;
import java.util.Scanner;

public class FileHandle1 {
    public static void main(String[]args) throws IOException {
        Scanner sc= new Scanner(System.in);

        try {
            System.out.println("Enter roll no.: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.println("enter name: ");
            String name = sc.nextLine();

            System.out.println("enter subject:");
            String subject = sc.nextLine();

            System.out.println("enter marks: ");
            int marks = sc.nextInt();

            sc.nextLine();

            System.out.println("enter name of existing file: ");
            String filename = sc.nextLine();


            FileWriter fw = new FileWriter(filename, true);
            fw.write("roll no. : " + roll+ "\n");
            fw.write("name: " + name+ "\n");
            fw.write("subject: " + subject+ "\n");
            fw.write("marks:" + marks+ "\n");
            fw.write("-------------------------\n");

            fw.close();


            System.out.println("Displaying contents of file: "  );
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        }
        catch(IOException e){
            System.out.println("error" + e.getMessage());
        }

        sc.close();
    }

}
