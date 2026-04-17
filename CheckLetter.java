package hello;

public class CheckLetter {
public void isCapital(char ch) {
	if(ch>='A'&& ch<='Z') {
		System.out.println("Capital letter");
	}else {
		System.out.println("Not a capital letter");
	}
}
	public static void main(String[] args) {
		CheckLetter d=new CheckLetter();
		d.isCapital('M');
		d.isCapital('m');

	}

}
