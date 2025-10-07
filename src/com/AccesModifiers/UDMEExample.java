package com.AccesModifiers;

public class UDMEExample {

	public void methodname1()  // Above the main Method 
	{
		System.out.println("Manual testing");
	}
	
	public void methodname2()
	{
		System.out.println("corejava");
	}
	public static void main(String[] args) {
		UDMEExample obj=new UDMEExample();
		obj.methodname1();
		obj.methodname2();  
		obj.methodname3();
		obj.methodname4();
		
		AccessModifiersExample obj1=new AccessModifiersExample();
		obj1.addition();
		obj1.substraction();
		obj1.multiplication();
		obj1.diviation();
	}
  public void methodname3()
  {
	  System.out.println("Automastion Testing");
	  
  }
  public void methodname4()
  {
	  System.out.println("SQL");
  }
}
