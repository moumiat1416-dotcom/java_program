package hello;

public class Functions {
      public void square(int a) {
    	int c=a*a;
    	System.out.println("Square="+c);
      }
      public void cube(int b) {
    	int d=b*b*b;
    	System.out.println("Cube="+d);
      }
	public static void main(String[] args) {
		Functions d=new Functions();
		d.square(7);
		d.cube(3);
	}

}
