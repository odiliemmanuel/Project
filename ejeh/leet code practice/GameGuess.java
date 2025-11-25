// A program that that generates two and three  integers and prompts the user to enter the sum the integers inputed
// Prints the results
//Breakdown:
// Generate two integers
// Prompt the user to enter or guess it's sum
// Print or display result
// Generate another three integers
// Prompt the user again to inputs it's sum
// Display it's sum
   

import java.util.Random;
import java.util.Scanner;

    public class GameGuess {
        public static void main(String...Odili) {
            Scanner input = new Scanner(System.in);
            Random random = new Random();

       
        int randomNumber1 = random.nextInt(1 , 12);
        int randomNumber2 = random.nextInt(1 , 12);
        int randomSum = (randomNumber1 + randomNumber2);
        int sum = 0;
        System.out.println(randomNumber1 +"\n" + randomNumber2);

           while(sum != randomSum){

        System.out.println("Enter and guess the sum of my two number between ");
            sum = input.nextInt();
                     
            if(sum < randomSum) {
                System.out.println("Too low, try again");
            }
            if(sum > randomSum) {
                System.out.println("Too high, try again");
            }

            
           if(sum == randomSum){
            System.out.println("Correct, try the next game 🥳️");      
            }
            System.out.println("NEXT GAME!!!😜️🤪️");
        int randomNumber1 = random.nextInt(1 , 10);
        int randomNumber2 = random.nextInt(1 , 10);
        int randomNumber3 = random.nextInt(1 , 10);
        int addition = 0;
           int randomAddition = (randomNumber1 + randomNumber2 + randomNumber3);

            System.out.println(randomNumber1 + "\n" + randomNumber2 + "\n" + randomNumber3);


              while(sum != randomSum){

        System.out.println("Enter and guess the sum of my two number between ");
            sum = input.nextInt();
                     
            if(sum < randomSum) {
                System.out.println("Too low, try again");
            }
            if(sum > randomSum) {
                System.out.println("Too high, try again");
            }

            
           if(sum == randomSum){
            System.out.println("Correct, try the next game 🥳️");      
            }
        }
    }
}

















