/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package loopslab.java;
import java.util.Scanner;
/**
 *
 * @author ATIL_CPE112
 */
public class LoopsLabJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("=== Java Loop Activities ===");
            System.out.println("1. Multiplication Table (for loop)");
            System.out.println("2. Sum of Natural Numbers (while loop)");
            System.out.println("3. Factorial Calculator (do-while loop)");
            System.out.println("4. Even and Odd Numbers (for loop)");
            System.out.println("5. Reverse Digits of a Number (while loop)");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: // Multiplication Table
                    System.out.print("Enter a number: ");
                    int num = sc.nextInt();
                    for(int i = 1; i <= 10; i++) {
                        System.out.println(num + " x " + i + " = " + (num * i));
                    }
                    break;

                case 2: // Sum of Natural Numbers
                    System.out.print("Enter a number: ");
                    int n = sc.nextInt();
                    int sum = 0, i = 1;
                    while(i <= n) {
                        sum += i;
                        i++;
                    }
                    System.out.println("Sum = " + sum);
                    break;

                case 3: // Factorial Calculator
                    System.out.print("Enter a number: ");
                    int factNum = sc.nextInt();
                    int fact = 1, j = 1;
                    do {
                        fact *= j;
                        j++;
                    } while(j <= factNum);
                    System.out.println("Factorial = " + fact);
                    break;
                    
                case 4: // Even and Odd Numbers
                    System.out.print("Enter a number: ");
                    int limit = sc.nextInt();

                    System.out.print("Even numbers: ");
                    for(int k = 1; k <= limit; k++) {
                        if(k % 2 == 0) {
                            System.out.print(k + " ");
                        }
                    }

                    System.out.print("Odd numbers: ");
                    for(int k = 1; k <= limit; k++) {
                        if(k % 2 != 0) {
                            System.out.print(k + " ");
                        }
                    }
                    System.out.println();
                    break;

                case 5: // Reverse Digits
                    System.out.print("Enter a number: ");
                    int number = sc.nextInt();
                    int reversed = 0;
                    while(number != 0) {
                        int digit = number % 10;
                        reversed = reversed * 10 + digit;
                        number /= 10;
                    }
                    System.out.println("Reversed: " + reversed);
                    break;

                case 6:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while(choice != 6);
        
        
            }
    
    
}
