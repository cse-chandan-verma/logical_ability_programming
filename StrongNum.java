import java.util.Scanner;
class StrongNum{
	public static int StrongNumber(int digit){
		int temp = digit;
		int digit_sum = 0;

		while(temp != 0){
			int n = temp%10;
			int product = 1;
			for(int i = 1; i <= n; i++){
				product *= i;
			}

			digit_sum += product;
			temp /= 10;
		}

		if(digit_sum == digit){
			return digit;
		}else{
			return 1;
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a digit: ");
		int digit = sc.nextInt();

		if(StrongNumber(digit) == digit){
			System.out.println(digit+" is a Strong Number");
		}else{
			System.out.println(digit+" is not a Strong Number");
		}
	}
}