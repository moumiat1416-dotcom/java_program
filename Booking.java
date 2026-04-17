package hello;

import java.util.Scanner;

public class Booking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		System.out.println("Enter weight of the parcel:");
		int weight=s.nextInt();
		System.out.println("Enter booking type (O for Ordinary, E for Express):");
		char type=s.next().charAt(0);
		
		s.nextLine();
		
		int charge=0;
		if(type=='O') {
			if(weight<=100) 
				charge=80;
			else if(weight>=101 && weight<=500) 
				charge=150;	
			else if(weight>=501 && weight<=1000) 
				charge=210;
			else 
				charge=250;
		}	
		
		
		else if(type=='E') {
			if(weight<=100)
				charge=100;
			else if(weight>=101 && weight<=500)
				charge=200;
			else if(weight>=501 && weight<=1000) 
				charge=250;
			else
				charge=300;
		}
		else {
			System.out.println("Invalid booking type");
		}
		
		

	}

}
