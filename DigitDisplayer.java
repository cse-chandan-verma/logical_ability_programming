class DigitDisplayer{
	public static void main(String[] args) {
		int i = 12345;

		while(i != 0){
			int temp = i % 10;
			System.out.println(temp);
			i /= 10;
		}


		//or 

		int num = 67895
		int r = 0;
		for(int i = num; i != 0; i /= 10){
			r = i % 10;
			System.out.println(r);
		}
	}
}