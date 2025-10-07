package com.ControlFlowStatemaents;

import java.util.Scanner;

public class DecisionMakingStatementsExample {
    public static void main(String[] args) {
		
    	
    	int a=20;
    	int b=10;
    	int c=15;
//    	//if statement
//      if(a>b)
//      {
//    	  System.out.println("a is greater then b");
//      }
  	
    //if-else
    	
//    if(a>b)
//    {
//    System.out.println("true");
//    
//    }
//    else
//    {
//    	System.out.println("false");
//    }
    	
    // if-else-if
    	
//    	if((a>b)&&(a>c))
//    	{
//    		System.out.println("a is  greater then b and c");
//    		
//    	}
//    	else
//    	   if(b<c)
//    	   {
//    		   System.out.println("b is greater than a and c");
//    	   }
//    	   else
//    	   {
//    		   System.out.println("c is greater than a and b");
//    	   }
    	
    	//nestead if
    	
//    	if(a<b)
//    	{
//    		System.out.println("a is greater than b");
//    		if(a>c)
//    		{
//    	System.out.println("a is not equal to c");
//    		}
//    	}
    	
    	
    	//Switch statement
    	
    	
    	int weekday=8;
    	switch(weekday)
    	{
    	case 1:
    		System.out.println("monday");
    		break;
    		
    	case 2:
    		System.out.println("Tuesday");
    		break;
    	
    	case 3: 
    		System.out.println("Wednesday");
    		break;
    	case 4:
    		System.out.println("Thursday");
    		break;
    	case  5:
    		System.out.println("Friday");
    		break;
    	case 6:
    		System.out.println("saturday");
    		break;
    	case 7:
    		System.out.println("Sunday");
    		break;
    		
    	default:
    		System.out.println("The above condition is not macth");
    	}
    	
    	
    	
    	
	}
}
