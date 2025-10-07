package com.AccesModifiers;

public class AccessModifiersExample {

	public void addition()
	{
		int a=20;
		int b=30;
		int c=a+b;
		System.out.println("The Value of c aafter addition:"+c);
	}
	
	public void substraction()
	{
		int a=20;
		int b=30;
		int c=a-b;
		System.out.println("The Value of  after substarction:"+c);
	}
	
	
	public static void main(String[] args) {
		
		 AccessModifiersExample	 a=new  AccessModifiersExample();
		a.addition();
		a.multiplication();
		a.substraction();
		a.diviation();
		

	}

	public void multiplication()
	{
		int a=20;
		int b=30;
		int c=a*b;
		System.out.println("The Value of c aftr mutipication:"+c);
		
		
	}
	public void diviation()
	{
		int a=20;
		int b=30;
		int c=a/b;
		System.out.println("The Value of c:"+c);
	}
	
}
