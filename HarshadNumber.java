import java.util.Scanner;
class HarshadNumber{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a digit: ");
		int num = sc.nextInt();

		int digit_sum = 0;
		int temp = num;

		while(temp != 0){
			digit_sum += temp%10;
			temp /= 10;
		}

		if(num%digit_sum == 0){
			System.out.println(num+" is Harshad Number");
		}else{
			System.out.println(num+" is not a Harshad Number");
		}
	}
}