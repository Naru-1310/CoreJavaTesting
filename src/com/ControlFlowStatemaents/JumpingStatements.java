package com.ControlFlowStatemaents;

public class JumpingStatements {

	
	public static int add(int a,int b)
	{
	int sum=(a+b);
	return sum;
	}
	
	
	
	public static void main(String[] args) {
		
		//break statement
//		for(int a=0;a<=5;a++)
//		{
//			if(a==3)
//			{
//				break;
//				
//			}
//			else
//			{
//				System.out.println(a);
//			}
//		}
		
		//continue; Statemante
		
//		for(int a=0;a<=5;a++)
//		{
//			if(a==4)
//			{
//				continue;
//			}
//			else
//			{
//				System.out.println(a);
//			}
//		}
		
		// return statement
		 
	int sum=add(10,20);
	System.out.println(sum);
		
	}

}
