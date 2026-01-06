import java.util.Scanner;
class NeonNumber{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a digit: ");
		int digit = sc.nextInt();
		int num = digit*digit;
		int digit_sum = 0;

		while(num != 0){
			digit_sum += num%10;
			num /= 10;
		}

		if(digit_sum == digit){
			System.out.println(digit+" is a Neon Number");
		}else{
			System.out.println(digit+" is not a Neon Number");
		}
	}
}