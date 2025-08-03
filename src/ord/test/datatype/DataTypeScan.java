package ord.test.datatype;

import java.util.Scanner;

public class DataTypeScan 
{
	public static void main(String[] args) 
	{
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter the Company Full name :");
		String company1 = s.nextLine();
		System.out.println("Company full name is :"+company1);
		
		System.out.println("Enter the Employee age :");
		byte age = s.nextByte();
		System.out.println("Your age is :"+age);
		
		System.out.println("Enter the Employee ID :");
		short atmpin = s.nextShort();
		System.out.println("Your Employee ID is :"+atmpin);
		
		System.out.println("Enter the Employee Pincode :");
		int pincode = s.nextInt();
		System.out.println("Your Pincode is :"+pincode);
		
		System.out.println("Enter the Employee Phone number :");
		long phone = s.nextLong();
		System.out.println("Your Phone number is :"+phone);
		
		System.out.println("Enter the Employee Weight : ");
		float weight = s.nextFloat();
		System.out.println("Your weight is :"+weight);
		
		System.out.println("Enter the Employee Salary : ");
		double salary = s.nextDouble();
		System.out.println("Your Salary is :"+salary);
		
		System.out.println("Enter the Company name :");
		String company = s.next();
		System.out.println("Company name is :"+company);
			
		System.out.println("Enter the Employee Marital Status :");
		boolean marital = s.nextBoolean();
		System.out.println("Marital Status is :"+marital);
	}
}
