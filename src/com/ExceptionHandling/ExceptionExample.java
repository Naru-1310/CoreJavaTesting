package com.ExceptionHandling;

public class ExceptionExample {

	public static void main(String[] args) {
		
		int a=9;
		int b=0;
		int result=0;
		try {
		 result=a/b;
		}
//		catch(ArithmeticException ae)
//		{
//			System.out.println(ae.toString());
//		}
//		System.out.println(result);
//		System.out.println("program execution");

	
	finally {
		System.out.println("program terminated");
	}
	}
}
