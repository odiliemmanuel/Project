import java.util.Random;
import java.util.Scanner;
        public class DoWhileLoop {
            public static void main(String[] args) {

            Random random = new Random();
            Scanner input = new Scanner(System.in);

     
            int guess = random.nextInt(1, 10);
        int count = 1;

        do {
         System.out.println("Enter a random number: " + (count));
             int numberRand = input.nextInt();
          }
            while (count <= 10); {
            
               count ++;
                if(numberRand < guess){
                    System.out.println("Number is too low, guess again");
                  }
                 if(numberRand > guess) {
                    System.out.println("Number is too high, guess again");
                }

                if (numberRand == guess){
                    System.out.println("Number Guessed Correctly, the number is " + guess);
                     
                }    
                    break;
            }     
       }
 }
