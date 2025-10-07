package com.OOPS;

public class MethodOverRiding1 {

	public void add(int a, int b)
	{
		System.out.println(a+b);
	}
	
	
	public static void main(String[] args) {
		
		MethodOverRiding1 obj=new MethodOverRiding1();
		obj.add(25, 35);
		
		 MethodOverRiding obj1=new  MethodOverRiding();
		 obj1.add(45, 75);
		
	}

}
