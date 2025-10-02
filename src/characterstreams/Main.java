package characterstreams;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void createFile(){
        //        create a new file
        try {

            File myFile = new File("maz.txt");
            if( myFile.createNewFile())
                System.out.println(myFile.getName() + " file created successfully at " + myFile.getAbsolutePath());
            else{
                System.out.println("file " + myFile.getName() + " already exists!");
            }
        }catch(IOException e){
            System.out.println("error occurred: " + e.getMessage());
        }

    }

// delete a file
    public static void deleteFile(){
        try{
            File myFile = new File("maz.txt");
           if(
                   myFile.delete())
               System.out.println(myFile.getName() + " deleted success");
           else
               System.out.println("something bad happened");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

/*  writing to a file
* Normally, FileWriter will overwrite a file if it already exists. If you want to
*  add new content at the end of the file (without deleting what's already there),
*  you can use the two-argument constructor and pass true as the second parameter.
* This puts the writer into append mode
*
* OTHER WAYS TO WRITE TO FILES
*   1. BufferedWriter - better for large text files, because it is faster and supports handy features.
    2. FileOutputStream - best for binary data (images, audio, PDFs)
    *
    * * OTHER WAYS TO READ FILES
    1. Scanner - best for simple text and when you want to parse numbers or words easily.
    2. BufferedReader - best for large text files, because it is faster and reads line by line.
    3. FileInputStream - best for binary data (images, audio, PDFs) or when you need full control of raw bytes.

*/

    public static void writeFile(){
        try {
            // check if its writable
            File file = new File("maz.txt");
            System.out.println("can write? " + file.canWrite());

            FileWriter writeFile = new FileWriter("maz.txt"); // will overwrite  existing text
          //  FileWriter writeFile = new FileWriter("maz.txt",true); // will append to the existing text
            writeFile.write("\nas i look into your eyes\n uuh baby i think i will cry uh my baby ");

            writeFile.close(); // a must to close


        } catch (IOException e) {
            System.out.println("something bad has occurred");
            System.out.println("error occurred: " +e.getMessage());
        }
    }

//    reading a file
    public static void readFile(){


              File readFile = new File("maz.txt");
           System.out.println("Can read? " + readFile.canRead());
           System.out.println("exists? " + readFile.exists());

          try( Scanner scanner = new Scanner(readFile)){ // used try-with-resources, scanner will auto close

           while (scanner.hasNextLine()){ // check if the file has other lines of text
             String output = scanner.nextLine(); // continue reading
               System.out.println(output);
           }
          // scanner.close();

       } catch (FileNotFoundException e){
           System.out.println("something bad has happened: " + e.getMessage());
       }


    }

    public static void main(String[] args) {
       // createFile();
      // deleteFile();
       //  writeFile();
        readFile();

    }
}
