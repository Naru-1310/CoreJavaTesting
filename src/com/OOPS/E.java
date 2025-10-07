package com.OOPS;

public class E extends D {

public void selGrid()
{
	System.out.println("selemium Grid");
	System.out.println(x+y);
}
	
	public static void main(String[] args) {
	E obj=new E();
	obj.selRC();
	obj.selWebDriver();
	obj.selGrid();
	}

}
