package com.Assignment;

public class JumpingStatementAssignment {

	
	public void checkEvenOdd(int num)  //Used to exit from a method and optionally return a value
	{
		if(num%2==0) {
			System.out.println(num+" is Even");
			return;
		}
			else
			{
				System.out.println(num+" is odd");
			}
		}
	

	public static void main(String[] args) {
		
		JumpingStatementAssignment obj=new JumpingStatementAssignment();	
		obj.checkEvenOdd(12);
		obj.checkEvenOdd(9);
		
	
		for(int i=1; i<=10;i++) //Used to exit a loop or switch statement immediately, even if the condition is still true.
			
		if(i==5)	
		{
		break;	
		}
		else
		{
			System.out.println(i);
		}
		System.out.println("@@@@@@@@@@@");
		
		for (int a=1;a<=5;a++) // Skips the current iteration and continues with the next iteration of the loop.
			
		if(a==3)
		{
		continue;	
		}
		else
		{
			System.out.println(a);
		}
		}
	}


