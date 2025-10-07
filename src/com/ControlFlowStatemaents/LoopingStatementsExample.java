package com.ControlFlowStatemaents;

public class LoopingStatementsExample {

	public static void main(String[] args) {
		
		//For Loop
		
//	for(int i=0;i<=5;i++)
//	{
//		System.out.println(i);//0,1,2,3,4,5
//	}
	
//	for(int k=1;k<=10;k=k+2)
//	{
//		System.out.println(k);//1,3,5,7,9
//	}
//		
//	for(int a=2;a<5;a--)
//	{
//		System.out.println(a);
//	}
		
		//While Loop
//		int a=2;
//		while(a<5)
//		{
//			System.out.println(a);
//			a++;
//		}
		
//		int a=2;
//		while(a>5)
//		{
//			System.out.println(a);
//			a++;
//		}	
		
		
		//Do While Loop
		
//		int a=0;
//		do
//		{
//			System.out.println(a);
//			a++;
//		}while(a<10);
		
		//Nested For Loop
		
		for(int week=1;week<4;week++)
		{
			System.out.println("week"+week);
		for(int day=1;day<7;day++)
		{
			System.out.println("day"+day);
		}
		}
	}

}
