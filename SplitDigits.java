package hello;

public class SplitDigits {
    public void SplitDigits(int n) {
    	while(n>0) {
    		int digit=n%10;
    		System.out.println(digit+" ");
    		n=n/10;
    	}
    }
	public static void main(String[] args) {
		SplitDigits d=new SplitDigits();
		d.SplitDigits(4327);

	}

}
