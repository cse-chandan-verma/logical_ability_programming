import java.util.Scanner;
class SpecialNumber{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a digit: ");
		int n = sc.nextInt();
		int digit_sum = 0;
		int digit_product = 1;
		int temp = n;

		while(temp != 0){
			int a = temp%10;
			digit_sum += a;
			digit_product *= a;
			temp /= 10;
		}

		if(digit_sum+digit_product == n){
			System.out.println(n+" is Special Number");
		}else{
			System.out.println(n+" is not a Special Number");
		}
	}
	
}