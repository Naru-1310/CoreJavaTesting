package com.Assignment;

public class Anvai {
	
	String sname;
	String fname;
	String School;
	int sid;
	int sfee;
	
	public static void main(String[] args) {
		
		Anvai a=new Anvai();

		a.sname = "Anavi";
		a.fname = "Amit";
		a.School = "Freedam";
		a.sid = 23;
		a.sfee= 3200;
		a.test1();
	}
	
	public  void test1()
	{
		System.out.println("student NAme Is"+" "+sname);
		System.out.println("Father Name IS"+" "+fname);
		System.out.println("School Name IS"+" "+School);
		System.out.println("Stusent Fee"+" "+sfee);
	}
	
	public static void teest2()
	{
		System.out.println();
	}
	
}
