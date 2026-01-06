import java.util.Scanner;
class RamanujanNumber{
	public static boolean checkRamanujan(int digit){
		int num = digit;
		int digit_sum = 0;
		int reverse = 0;

		while(num != 0){
			int temp = num%10;
			digit_sum += temp;
			num /= 10;
		}

		int n = digit_sum;
		while(n != 0){
			int temp = n%10;
			reverse = (reverse*10)+temp;
			n /= 10;
		}

		int product = digit_sum*reverse;
		if(product == digit){
			return true;
		}

		return false;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a digit: ");
		int digit = sc.nextInt();

		if(checkRamanujan(digit)){
			System.out.println(digit+" is a Ramanujan Number");
		}else{
			System.out.println(digit+" is not a Ramanujan Number");
		}
	}
}