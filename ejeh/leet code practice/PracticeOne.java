// A program that collects five scores.
// Calculates and sort for the maximum and minimum.
// Prints out the maximum and minimum on the console.


import java.util.Scanner;    
    public class PracticeOne {
        public static void main(String...Odili) {

        Scanner input = new Scanner(System.in);


        int largestNumber = 0;
        int smallestNumber = 0;
        int userPrompt  = 0;



    System.out.println("Enter Score 1 ");
        largestNumber = input.nextInt();;
        smallestNumber = largestNumber;


        for(int count = 2; count <= 5; count ++){
         System.out.println("Enter Score " + count);
       
        largestNumber = input.nextInt();
        smallestNumber = largestNumber;

        if (userPrompt > largestNumber){
        System.out.print(largestNumber);
        }

        if(userPrompt < smallestNumber){
        System.out.print(smallestNumber);
        }
            
        }
        System.out.println("The Largest Number is " + largestNumber);
        System.out.println("The Smallest Number is " + smallestNumber);

//        System.out.println("Enter First Score ");
//            int firstScore = input.nextInt();
//
//          System.out.println("Enter Second Score ");
//            int secondScore = input.nextInt();
//
//
//          System.out.println("Enter Third Score ");
//            int thirdScore = input.nextInt();
//
//
//
//          System.out.println("Enter Fourth  Score ");
//            int fourthScore = input.nextInt();
//
//        
//              System.out.println("Enter Fifth Score ");
//            int fifthScore = input.nextInt();
//
//
//
//    int maximum = 0;
//    int minimum = 0;
//
//
//        if(firstScore > secondScore && firstScore > thirdScore && firstScore > fourthScore && firstScore > fifthScore){
//            System.out.println("The maximum is " + firstScore);
//        }
//         else if(firstScore < secondScore && firstScore < thirdScore && firstScore < fourthScore && firstScore < fifthScore){
//            System.out.println("The minimum is " + firstScore);
//        }
//
//
//        
//        if(secondScore > firstScore && secondScore > thirdScore && secondScore > fourthScore && secondScore > fifthScore){
//            System.out.println("The maximum is " + secondScore);
//        }
//            
//        else if(secondScore < firstScore && secondScore < thirdScore && secondScore < fourthScore && secondScore < fifthScore){
//            System.out.println("The minimum is " + secondScore);
//        }
//      
//
//        
//        if(thirdScore > firstScore && thirdScore > secondScore && thirdScore > fourthScore && thirdScore > fifthScore){
//            System.out.println("The maximum is " + thirdScore);
//        }
//            
//        else if(thirdScore < firstScore && thirdScore < secondScore && thirdScore < fourthScore && thirdScore < fifthScore){
//            System.out.println("The minimum is " + thirdScore);
//        }
//
//
//
//         if(fourthScore > firstScore && fourthScore > secondScore && fourthScore > thirdScore && fourthScore > fifthScore){
//            System.out.println("The maximum is " + fourthScore);
//        }
//            
//        else if(fourthScore < firstScore && fourthScore < secondScore && fourthScore < thirdScore && fourthScore < fifthScore){
//            System.out.println("The minimum is " + fourthScore);
//        }
//
//        
//         if(fifthScore > firstScore && fifthScore > secondScore && fifthScore > thirdScore && fifthScore > fourthScore){
//            System.out.println("The maximum is " + fifthScore);
//        }
//            
//        else if(fifthScore < firstScore && fifthScore < secondScore && fifthScore < thirdScore && fifthScore < fourthScore){
//            System.out.println("The minimum is " + fifthScore);
//        }
//        
//

        }
    }


























