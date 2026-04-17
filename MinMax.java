package hello;

public class MinMax {

	public static void main(String[] args) {
		int a[]= {11,14,6,9,15,7,20};
		int min=a[0];
		int max=a[0];
		for(int i=0;i<a.length;i++) {
		if(a[i]>max) {
			max=a[i];
		}else if(a[i]<min) {
			min=a[i];
		}
	}
		System.out.println("Minimum value="+min);
		System.out.println("Maximum value="+max);
		

	}

}
