import java.util.Scanner;

class DisariumNumber{
	public static int checkLength(int n){
		int length = 0;
		while(n != 0){
			int temp = n%10;
			length++;
			n /= 10;
		}

		return length;

	}

	public static int checkDisarium(int n){
		int l = checkLength(n);
		int sum = 0;
		int num = n;

		while(num != 0){
			int temp = num%10;
			sum += (int)Math.pow(temp,l);
			l--;
			num /= 10;
		}

		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();

		if(checkDisarium(n) == n){
			System.out.println(n+" is Disarium Number");
		}else{
			System.out.println(n+" is not a Disarium Number");
		}
	}
}