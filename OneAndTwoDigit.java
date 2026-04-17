package hello;

public class OneAndTwoDigit {

	public static void main(String[] args) {
		int a[]= {2,12,4,9,18,25,3,32,20,1};
		int one=0;
		int two=0;
		for(int i=0;i<10;i++) {
			if(a[i]<10) {
				one=one+a[i];
			}else {
				two=two+a[i];
			}
			
		}
		System.out.println("Sum of One-Digit Numbers="+one);
		System.out.println("Sum of Two-Digit Numbers="+two);			
		
	}

}
