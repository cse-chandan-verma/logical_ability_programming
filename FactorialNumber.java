import java.util.Scanner;
class FactorialNumber{
	public static void factorial(int n){
		int product = 1;
		for(int i = 1; i <= n; i++){
			product *= i;
		}
		System.out.println("Factorial of "+n+" is : "+product);
	}
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 System.out.print("Enter a digit: ");
		 int n = sc.nextInt();
		 factorial(n);
	}
}