package binarystreams;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    // copying an image/binary data
    public static void copyFile() {

//        check if output file exists to prevent copying repeatedly
        File outputFile = new File("barbie-video-copy");
        if (outputFile.exists()) {
            System.out.println(outputFile.getName() + " already exists. ");
            System.out.print("Do you want to delete it? 1. yes 2. No (type your choice):_");

            try{
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();

            if (choice == 1) {
                outputFile.delete();
                System.out.println(outputFile.getName() + " deleted");
                System.out.println("copying again..");

                copyFile();

            } else {
                System.out.println("exiting...");
                return;
            }
                return;
            }catch (InputMismatchException e){
                System.out.println("Something bad happened: " + e.getMessage());
                copyFile();
            }}
// calculate size of input file
            File inputFile = new File("barbie-girl-video.mp4");
            long fileSize = inputFile.length();
            System.out.println("file size in bytes " + fileSize);
            long copiedBytes = 0;

            try (
                    FileInputStream input = new FileInputStream("barbie-girl-video.mp4");
                    FileOutputStream output = new FileOutputStream("barbie-video-copy")) {

                int bytesRead;

                long startTime = System.nanoTime();
                while ((bytesRead = input.read()) != -1) { // copy byte by byte until EOF
                    output.write(bytesRead);
                    copiedBytes++;

//                print progress
                    long progress = (copiedBytes * 100) / fileSize;
                    System.out.print("\rcopying " + progress + "% at byte " + copiedBytes);  //moves the cursor back to the start of the same line
                }
                long endTime = System.nanoTime();
                //  calculate the duration in milliseconds
                long duration= (endTime - startTime)/1_000_000_000;

                System.out.println("\nFile copied successfully. Total size: " + fileSize + " bytes");
                System.out.println("Time taken: " + duration + " seconds");





            } catch (Exception e) {
                System.out.println("Something occurred: " + e.getMessage());
            }

        }


        public static void main (String[]args){
            copyFile();

        }
    }

