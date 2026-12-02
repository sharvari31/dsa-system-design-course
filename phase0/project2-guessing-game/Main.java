public class Main{

public static void main(String[] args){
    int secretNumber = 42;
    int guess = 30;
    
    if(guess < secretNumber){
        System.out.println("Your guess is too low.");
    } else if(guess > secretNumber){
        System.out.println("Your guess is too high.");
    } else {
        System.out.println("Congratulations! You guessed the secret number.");
    }
}}