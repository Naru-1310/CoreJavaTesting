package com.OOPS;

public class MethodOverLoadingExample {

	public void add(int a,int b)
	{
	System.out.println(a+b);	
	}
	
	public void add(int a, int b, int c)
	{
		System.out.println(a+b+c);
	}
	
	public static void main(String[] args) {
	
		MethodOverLoadingExample obj=new MethodOverLoadingExample();
		
		obj.add(30, 20);
		obj.add(30, 50, 70);
	}

}
