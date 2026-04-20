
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

import java.io.*;
import java.util.*;

public class SalesFileIO {

    public static double[][] readSalesData(String filename)
            throws FileNotFoundException {

        File file = new File(filename);
        Scanner input = new Scanner(file);

        ArrayList<double[]> rows = new ArrayList<>();

//        while (input.hasNextLine())
//        {
//            String line = input.nextLine();
//
//            String[] tokens = line.split(" ");
//
//            double[] row = new double[tokens.length];
//
//            for (int i = 0; i < tokens.length; i++)
//            {
//                row[i] = Double.parseDouble(tokens[i]);
//            }	
//
//            rows.add(row);
//        }
//        
//        
        
        while (input.hasNextLine())
        {
            String line = input.nextLine().trim();

            if (line.isEmpty())
                continue;

            String[] tokens = line.split("\\s+");

            double[] row = new double[tokens.length];

            for (int i = 0; i < tokens.length; i++)
            {
                row[i] = Double.parseDouble(tokens[i]);
            }

            rows.add(row);
        }

        input.close();

        double[][] data = new double[rows.size()][];

        for (int i = 0; i < rows.size(); i++)
        {
            data[i] = rows.get(i);
        }

        return data;
    }



    public static void writeSummary(String filename, double[][] data)
            throws IOException {

        PrintWriter output = new PrintWriter(filename);

        double total = SalesDataUtility.getTotal(data);
        double avg = SalesDataUtility.getAverage(data);

//        output.println("Total sales: " + total);
//        output.println("Average sale: " + avg);
        output.printf("Total sales: %.2f%n", total);
        output.printf("Average sale: %.2f%n", avg);
        
        ////////////////////////////////////////////////////
        // Row totals
        for (int r = 0; r < data.length; r++)
        {
            output.println("Row " + r + " total: " +
                    SalesDataUtility.getRowTotal(data, r));
        }
        
        ////////////////////////////////////////////////////
        // Column totals
        for (int c = 0; c < data[0].length; c++)
        {
            output.println("Column " + c + " total: " +
                    SalesDataUtility.getColumnTotal(data, c));
        }

        output.close();
    }
}