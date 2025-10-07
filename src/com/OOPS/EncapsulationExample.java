package com.OOPS;

public class EncapsulationExample {

	String name="liveTech";
	int age=21;
	public void talk()
	{
		System.out.println("My name is :"+name);
		System.out.println("my age is :"+age);
	}
	
	
	
	public static void main(String[] args) {
		 EncapsulationExample obj=new  EncapsulationExample();
		 obj.talk();
		
		
		
	}

}
