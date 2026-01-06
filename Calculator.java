import java.util.Scanner;
import java.util.*;
class Calculator{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean condition = true;

		do{
			System.out.println("Select Your Choice: ");
			System.out.println("1. Addition");
			System.out.println("2. Subtraction");
			System.out.println("3. Multiplication");
			System.out.println("4. Division");
			System.out.println("5. Exit");

			int choice = sc.nextInt();

			switch(choice){
			case 1 : {
				System.out.print("Enter the first number: ");
				int first = sc.nextInt();
				System.out.print("Enter the second number: ");
				int second = sc.nextInt();
				System.out.println("Addition of "+first+" and "+second+" is: "+Math.addExact(first, second));
				System.out.println();
				break;
			}
			case 2 : {
				System.out.print("Enter the first number: ");
				int first = sc.nextInt();
				System.out.print("Enter the second number: ");
				int second = sc.nextInt();
				System.out.println("Subtraction of "+first+" and "+second+" is: "+ Math.subtractExact(first, second));
				System.out.println();
				break;
			}
			case 3 : {
				System.out.print("Enter the first number: ");
				int first = sc.nextInt();
				System.out.print("Enter the second number: ");
				int second = sc.nextInt();
				System.out.println("Multiplication of "+first+" and "+second+" is: "+Math.multiply(first, second));
				System.out.println();
				break;
			}
			case 4 : {
				System.out.print("Enter the first number: ");
				int first = sc.nextInt();
				System.out.print("Enter the second number: ");
				int second = sc.nextInt();
				System.out.println("Quotient : "+ Math.floorDiv(first, second));
				System.out.println("Remainder : "+Math.floorMod(first, second));
				System.out.println();
				break;
			}
			case 5 : {
				condition = false;
				System.out.println("Thanks You! Visit Again!");
			}

			default: {
				System.out.println("Invalid choice!!! Please Try Again!");
				System.out.println();
			}
		}

		}while(condition != false);
	}
}



/*Select the choice 
1. Addition                              Math.addExact
2. Subtraction                           Math.
3. Multiplication
4. Division  --> Quotient 
             --> Remainder

5. Exit

exit message : Thank you! Visit Again


If user press 1  
Enter the First integer -
Enter the second integer - 
Addition of first and second is - ans

again goes to choices until the user press exit 

exception case: IF they mistakenly press other number than 1 - 5 then give the message "Invalid choice! Please Try Again!"
then again show the choices until they press 5


Create Switch case for choice and create methods for each choice */