package hello;

public class Sequence {

	public void series1() {
		for(int i=2;i<=16;i=i+2) {
			System.out.print(i+" ");
		}
		System.out.println();
	}
	public void series2() {
		for(int i=50;i>=0;i=i-10) {
			System.out.print(i+" ");
		}
		System.out.println();
	}
	public static void main(String[] args) {
		Sequence d=new Sequence();
		d.series1();
		d.series2();

	}

}
