/*
 * Class: CMSC203 
 * Instructor:Grigoriy Grinberg
 * Description: Property Management Application
 * Due: 04/20/2026
 * Platform/compiler:
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: HUA CHUN CHENG.
*/

import java.io.IOException;
import java.util.Scanner;

public class SalesAppDriver {

    public static void main(String[] args) throws IOException {

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter input file name: ");
        String inputFile = keyboard.nextLine();

        System.out.print("Enter output file name: ");
        String outputFile = keyboard.nextLine();

        double[][] data = SalesFileIO.readSalesData(inputFile);

        SalesFileIO.writeSummary(outputFile, data);

        System.out.println("Summary written to " + outputFile);

        keyboard.close();
        
    }
}