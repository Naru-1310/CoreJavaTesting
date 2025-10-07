package com.Constructors;

public class ExaplicitConstrouctoreExample {

	public int i;
	
	public static void main(String[] args) {
		ExaplicitConstrouctoreExample e=new ExaplicitConstrouctoreExample(40);
		System.out.println(e.i);
	}
//public ExaplicitConstrouctoreExample()
//{
//	i=20;
//	System.out.println(i);
//}
	public ExaplicitConstrouctoreExample(int a)
	{
		i=a;
	}
}

