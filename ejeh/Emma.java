import java.util.Scanner;
     public class Emma {
         public static void main(String[] args) {

         Scanner input = new Scanner(System.in);

        Math myMath = new Math();

        int a = 2;
        int b = 3;

        int answer = (int)myMath.pow(a,b);

        System.out.println(answer);
        
//
//int option = 0;
//int petroleumOption = 0;
//int buyingType = 0;
//int litres = 0;
//int amount = 0;
//
//String menu = """
//Welcome to GBeda Station !!
//
//1. Buy Petroleum
//
//2. Show Transaction History
//
//""";
//System.out.println(menu);
//
//do{
//System.out.print("Enter any option from the above (1 or 2):  ");
//    option = input.nextInt();
//  
//  switch(option){
//
//    case 1:
//             System.out.println("Buy Petroleum\n");
//             String petrolMenu = """
//             Available Petroleum
//
//             1. Petrol    =>  650/litre
//
//             2. Diesel    =>  720/litre
//
//             3. Kerosene  =>  550/litre
//
//             4. Gas       =>  480/litre 
//             """;
//             System.out.println(petrolMenu);
//             System.out.print("Please select an option: ");
//                petroleumOption = input.nextInt();
//
//                switch(petroleumOption){
//
//                   case 1:
//                          System.out.println("Petrol");
//                          String buyingOption = """
//
//                           1. Litre 
//
//                              OR
//
//                           2. Amount
//                           """;
//                          System.out.println(buyingOption);
//                          System.out.println("Litre or amount:");
//                          System.out.print("Enter any option 1 or 2: ");
//                             buyingType = input.nextInt();
//
//
//                            switch(buyingType){
//
//                                case 1:
//                                    System.out.println("Litre");
//                                    System.out.print("How many litre of petrol are you buying(650/L): ");
//                                        litres = input.nextInt();
//
//                                     amount = litres * 650;
//                                     System.out.printf("Amount:\t%d%nLitres:\t%d%n", amount, litres);break;
//                                     
//
//
//                                 case 2:
//                                      System.out.println("Amount");
//                                        System.out.print"How much Petrol are you buying(650/L):  ");
//                                           amount = input.nextInt();
//
//                                        litres = amount/650;
//                                        System.out.printf("Amount:\t%d%nLitres:\t%d%n", amount, litres);
//                                    
//                            }
//                        
//               }
//            
//                
//
//
//    case 2:
//            System.out.println("Show Transaction History");
//
//   
//    default:
//        System.out.println("Invalid Entry, please enter 1 or 2: ");
//    }
//        
//       
//  }
//
// while(option < 1 || option > 2);   
//
//
//
//
//


















































//
//        char [][] gameBox = new char [3][3];
//
//        char currentPlayer = 'X';
//
//        for(int row = 0; row < gameBox.length; row ++){
//
//            for(int column = 0; column < gameBox.length; column ++){ 
//
//                gameBox[row][column] = ' ';
//                System.out.println("Welcome to THE FLASH'S GAME of ");
//                System.out.print(gameBox[row][column] + " |");
//               
//            }
//
//            System.out.println();
//        }
//
//
//        int counter = 0;
//
//        while(counter < 9){
//
//            System.out.println("Player " + currentPlayer + " enter a row from(0, 1, 2): ");
//                int row = input.nextInt();
//
//            System.out.println("Player " + currentPlayer + " enter a column from(0, 1, 2): ");
//                int column = input.nextInt();
//
//            if(row >= 0 && row < 3 && column >= 0 && column < 3 && gameBox[row][column] == ' '){
//
//                gameBox[row][column] = currentPlayer;
//
//                  counter ++;
//            
//                for(int count = 0; count < 3; count ++){ 
//                    for(int index = 0; index < 3; index ++){
//
//                        System.out.print(" " + gameBox[count][index] + " |");
//                    } 
//                    System.out.println();      
//                }
//
//                System.out.print(grade)
//
//                if(currentPlayer == 'X'){
//
//                   currentPlayer = 'O';
//                  }
//
//                 else{
//                    currentPlayer = 'X';
//                 }            
//    
//                      
//            }
//
//            else{
//                System.out.println("Invalid Entry, please try again");
//            }
//        
//        
//        }
//
//
        


        










































//        int [][] grades = {
//                         0   1   2
//                          {67,100,200},
//                          {50,50,50},
//                          {20,300,49} 
//                                        };
//
//
//     
//                int minimum = grades[0][0];
//                int maximum = grades[0][0];
//                int lowestIndex = 0;
//                int largestIndex = 0;
//                int total = 0;
//                double average = 0.0;
//                int pass = 0;
//                int fail = 0;
//
//            for(int count = 0; count < grades.length; count ++){
//                maximum = grades[0][0];
//                minimum = grades[0][0];
//                total = 0;
//                pass = 0;
//                fail = 0;
//                
//                
//                for(int index = 0; index < grades[count].length; index ++){
//                    
//                    total += grades[index][count];
//
//                    if(grades[index][count] >= 50){
//                         pass ++;
//                     }
//
//                     else{
//                        fail ++;
//                     }
//
//                
//                        if(grades[index][count] > maximum){
//                            maximum = grades[index][count];
//                            largestIndex = index;
//                                
//                            
//                            
//                         }   
//                    
//                        else if(grades[index][count] < minimum){
//                            minimum = grades[index][count];
//                            lowestIndex = index;
//                        }
//
//                  }   
//                    average = total/grades.length;
//                System.out.println("Subject " + (count +1));
//                System.out.println("The highest scoring student is Student " + (largestIndex + 1) + " scoring " + maximum);
//                System.out.println("The lowest scoring student is Student " + (lowestIndex + 1) + " scoring " + minimum);
//                System.out.println("Total Score: " + total);
//                System.out.println("Average Score: " + average);
//                System.out.println("Number of Passes: " + pass);
//                System.out.println("Number of Fails: " + fail);
//                 
//
//                System.out.println();         
//
//               }









//
//                            int totals = 0;
//                int [] total = new int[3];
//
//                for(int row = 0; row < grades.length; row ++){
//                    totals = 0;
//                    for(int column = 0; column < grades.length; column ++){
//
//                            totals += grades[row][column];
//
//                            total[row] = totals;
//                       
//                    }
//
//                     
//
//                }
//
//                for(int count : total){
//                    
//                        System.out.println(count + " ");
//                    }
//                    
//
//                double [] average = new double[grades.length];
//
//                 int size = grades.length;
//
//                for(int count = 0; count < grades.length; count ++){
//            
//                    average[count] = (double)total[count]/size;
//                }
//
//                    for(double count : average){
//               System.out.printf("%.2f%n",count);
//            }
//
//
//
//                
//
//            int [] position = new int[average.length];
//            
//            for(int pick = 0; pick < average.length; pick ++){
//                
//              int  positions = 1;
//
//                for(int compare = 0; compare < average.length; compare ++){
//
//                    if(average[pick] > average[compare]){
//                    positions ++;
//                              
//                    
//                    }   
//
//                     position[pick] = positions;            
//            }
//
//            
//        }
//          
//            for(int count : position){
//                
//                System.out.println(count);
//             }
//



         }       
    
            
    }
     




























   
