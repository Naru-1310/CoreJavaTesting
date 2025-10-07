package com.Assignment;

import java.util.Arrays;

public class StringAssinment {
  public static void main(String[] args) {
	  
	//Question No1 // use Length 
	  
	  String a1="Testing Tools";
	  System.out.println("Question No 1 Ans:"+a1.length());
	
	// Question No2 // use subString(0, 3) 
	  
	String a2="<space><space>Testing<space>Tools<space><space><space>";
	System.out.println(a2.indexOf("T"));
	System.out.println(a2.lastIndexOf("ls"));
	System.out.println("Question No 2 Ans:"+a2.substring(14, 33));
	
	
  //Question No 3&4
	String a3="Testing Tools"; 
			
	System.out.println("Question No 3 Ans:"+a3.toLowerCase());
	System.out.println("Question No 4 Ans:"+a3.toUpperCase());
	
	//Question no 5
	
	System.out.print("Question No 5 Ans:"+a3.startsWith("Tes"));
	System.out.println(","+a3.endsWith("he"));
	//Question no 6&7&8&9
	System.out.println("Question No 6 Ans:"+a3.indexOf("T"));
	System.out.println("Question No 7 Ans:"+a3.lastIndexOf("T"));
	System.out.println("Question No 8 Ans:"+a3.charAt(5));
	System.out.println(("Question No 9 Ans:"+a3.replace("s","k")));
	
	//Question 10&11
	System.out.println("Question No 10 Ans:"+a3.contains("G"));
	
	System.out.println("Question No 11 Ans:"+a3.contains("g"));
	
	//Question No 12
	 String a4="Tes@tin@g to@ols";
	System.out.println("Question No 12 Ans:"+Arrays.toString(a4.split("\\@")));
	
	//Question N0 13
	System.out.println("Question No 13 Ans:"+a3.substring(0, 5));
	System.out.println("Question no 14 Ans:"+a3.substring(8));
	
	//Question No 15 
	String a5="Testing Tool";
	System.out.println("Question No 15 Ans:"+a5.replaceAll("Testing Tool","Manual testing" ));
	
    }


}
