import java.io.*;
import java.util.Scanner;

public class NoteApp {

    public static void main(String[] args)
            throws Exception {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("1.Add Note");
            System.out.println("2.View Notes");
            System.out.println("3.Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Enter Note: ");
                    String note = sc.nextLine();

                    FileWriter fw =
                            new FileWriter(
                                    "notes.txt",
                                    true);

                    fw.write(note + "\n");
                    fw.close();

                    System.out.println("Saved!");

                    break;

                case 2:

                    BufferedReader br =
                            new BufferedReader(
                                    new FileReader(
                                            "notes.txt"));

                    String line;

                    while((line = br.readLine()) != null) {
                        System.out.println(line);
                    }

                    br.close();

                    break;

                case 3:
                    System.exit(0);
            }
        }
    }
}