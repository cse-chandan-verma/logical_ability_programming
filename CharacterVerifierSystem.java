class CharacterVerifierSystem{
	public static void main(String[] args) {
		
		char ch = 'a';

		if((ch >= 48) && (ch <= 57)){
			System.out.println(ch+ " is a Digits");
		}
		else if((ch == 'A') || (ch == 'I') || (ch == 'O') || (ch == 'U') || (ch == 'E')){
			System.out.println(ch+" is a UpperCase Vowel Alphabet");
		}
		else if((ch == 'a') || (ch == 'e') || (ch == 'i') || (ch == 'o') || (ch == 'u')){
			System.out.println(ch+" is a LowerCase Vowel Alphabet");
		} 
		else if ((ch >= 65) && (ch <= 90)){
			System.out.println(ch+" is a UpperCase Consonant Alphabet");
		} 
		else if ((ch >= 97) && (ch <= 122)){
			System.out.println(ch+" is a LowerCase Consonant Alphabet");
		}
		else{
			System.out.println(ch+" is a symbol");
		}
	}
}