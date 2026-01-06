import java.util.Scanner;
class DivisorFactorDisplayer{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the digit: ");
		int num = sc.nextInt();

		for(int i = 1; i <= num; i++){
			if(num%i == 0){
				System.out.print(i+" ");
			}
		}
	}
}