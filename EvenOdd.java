import java.util.Scanner;

// if statements in Java.
public class EvenOdd {
 public static void main(String[] args) {
  Scanner input = new Scanner(System.in);
  
  System.out.println("Please enter your number: ");
  int number = input.nextInt();
  
  if (number % 2 == 0) {
   System.out.println("This is an even number");
  } else {
   System.out.println("This is an odd number");
  }
  
  input.close();
 }
}
