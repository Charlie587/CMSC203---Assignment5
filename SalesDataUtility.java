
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

public class SalesDataUtility {
	   
    ////////////////////////////////////////////////////
    // Get total :
	public static double getTotal(double[][] data){
		
		double total =0;
		
		for(int row=0; row < data.length ;row++) {
			
			for(int col=0; col<data[row].length;col++) {
				
				total = total+  data[row][col];
				
			}
		}
		return total;
	}
	
	
	
//    public static double getTotal(double[][] data) {
//        double total = 0;
//
//        for (int row = 0; row < data.length; row++)
//        {
//            for (int col = 0; col < data[row].length; col++)
//            {
//                total += data[row][col];
//            }
//        }
//
//        return total;
//    }
//    
	   
    ////////////////////////////////////////////////////
    // get Average : 
	public static double getAverage(double[][] data){
		double total = 0;
		int count = 0 ;
		
		for(int row=0; row <data.length ;row++) {
			
			for(int cols = 0; cols < data[row].length; cols++) {
				
				total = total+data[row][cols];
				count++;
			}
			
		}
		
		return total/count ;
		
	}
	

//    public static double getAverage(double[][] data) {
//        double total = 0;
//        int count = 0;
//
//        for (int row = 0; row < data.length; row++)
//        {
//            for (int col = 0; col < data[row].length; col++)
//            {
//                total += data[row][col];
//                count++;
//            }
//        }
//
//        return total / count;
//    }

    public static double getRowTotal(double[][] data, int row) {
    	
        double total = 0;

        for (int col = 0; col < data[row].length; col++)
        {
            total += data[row][col];
        }

        return total;
    }

    public static double getColumnTotal(double[][] data, int col) {
        double total = 0;

        for (int row = 0; row < data.length; row++)
        {
            if (col < data[row].length)
            {
                total += data[row][col];
            }
        }

        return total;
    }

    
    
    
    public static double getHighestInRow(double[][] data, int row)
    {
        double highest = data[row][0];

        for (int col = 0; col < data[row].length; col++)
        {
            if (data[row][col] > highest)
            {
                highest = data[row][col];
            }
        }

        return highest;
    }
    
   
    
    public static double getLowestInRow(double[][] data, int row) {
    	
        double lowest = data[row][0];

        for (int col = 0; col < data[row].length; col++)
        {
            if (data[row][col] < lowest)
            {
                lowest = data[row][col];
            }
        }

        return lowest;  	
    
    	
    }

    
    ////////////////////////////////////////////////////
    // get highest value 
    public static double getHighestInArray(double[][] data) {
        double highest = data[0][0];

        for (int row = 0; row < data.length; row++)
        {
            for (int col = 0; col < data[row].length; col++)
            {
                if (data[row][col] > highest)
                {
                    highest = data[row][col];
                }
            }
        }

        return highest;
    }
    
    
    ////////////////////////////////////////////////////
    // get Lowest
    public static double getLowestInArray(double[][] data) {
        double Lowest = data[0][0];

        for (int row = 0; row < data.length; row++)
        {
            for (int col = 0; col < data[row].length; col++)
            {
                if (data[row][col] < Lowest)
                {
                  Lowest = data[row][col];
                }
            }
        }

        return Lowest;
    }

}
