import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileHandling {

    public static void CreatingFile() {
        try {
            File myobj = new File("Output.txt");
            if (myobj.createNewFile()) {
                System.out.println("File Created: " + myobj.getName());
            } else {
                System.out.println("File Already Exist.");
            }
        } catch (IOException e) {
            System.out.println("An Error Occured.");
            e.printStackTrace();
        }
    }

    public static void WritingFile() {
        try {
            FileWriter myobj = new FileWriter("Output.txt");
            myobj.write("This Will Write");
            myobj.write("\nThis Will Write to Another Line");
            System.out.println("Got Write");
            myobj.close();
        } catch (IOException e) {
            System.out.println("An Error Occured.");
            e.printStackTrace();
        }
    }

    public static void Datatypes() {
        File myobj = new File("Output.txt");
        if (myobj.exists()) {
            System.out.println("File Name: " + myobj.getName());
            System.out.println("Absolute Path: " + myobj.getAbsolutePath());
            System.out.println("Writeable: " + myobj.canWrite());
            System.out.println("Readable: " + myobj.canRead());
            System.out.println("File Size In Bytes: " + myobj.length());
        } else {
            System.out.println("The File Doesn't Exist.");
        }
    }

    public static void ReadFile() {
        try {
            File myobj = new File("Output.txt");
            Scanner input = new Scanner(myobj);
            while (input.hasNextLine()) {
                String data = input.NextLine();
                System.out.println(data);
            }
            input.close();
        } 
    }


    public static void main(String[] args) {

        CreatingFile();
        // WritingFile();
        // Datatypes();
        // ReadFile();

         

        
        
    }
}