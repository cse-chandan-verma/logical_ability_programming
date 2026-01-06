import java.util.Scanner;

class Palindrome{
	public static int check(int num){
		int reverse = 0;

		while(num != 0){
			int temp = num%10;
			reverse = (reverse*10) + temp;
			num /= 10;
		}

		return reverse;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();

		if(check(num) == num){
			System.out.println(num+" is a Palindrome Number");
		}else{
			System.out.println(num+" is not Palindrome Number");
		}
	}

}