package com.Strings;

import java.util.Arrays;

public class StringExample {
	public static void main(String[] args) {
		
		
		String s1="LiveTech";
		System.out.println(s1);
		
		String s2= "Livetech123@gmail.com";
		System.out.println(s2);
		
		
		String s3="Hello";
		String s4=new String("Hello");
		String s5="Hello";
		String s6=new String("Hello");
		
		System.out.println(s3==s4);//false
		System.out.println(s4==s6);//false
		System.out.println(s3==s5);//True
		System.out.println(s3==s6);//false
		
		
		//equals()
		System.out.println(s3.equals(s4));
		System.out.println(s3.equals(s6));
		System.out.println(s4.equals(s5));
		System.out.println(s4.equals(s6));
		
		
		//equalsIgnoreCase()
		
		String s7="HelloWorld";
		String s8="HELLOWORLD";
		
		System.out.println(s7.equals(s8));//false
		System.out.println(s7.equalsIgnoreCase(s8));//true
		
		//contains()
		System.out.println(s7.contains("W"));
		System.out.println(s7.contains("l"));
		System.out.println(s7.contains("o"));
		System.out.println(s7.contains("z"));
		
		//startsWith()
		System.out.println(s8.startsWith("H"));
		System.out.println(s8.startsWith("h"));
		System.out.println(s1.startsWith("L"));
		
		//endsWith()
		System.out.println(s7.endsWith("d"));
		System.out.println(s1.endsWith("h"));
		System.out.println(s7.endsWith("l"));
		
		//length()
		System.out.println(s1.length());
		System.out.println(s2.length());
		System.out.println(s3.length());
		
		//Trim()
		String s9="  Hello World   ";
		System.out.println(s9.length());
		System.out.println(s9.trim());
		System.out.println(s9.trim().length());
		
		//toLoerCase()
		System.out.println(s8.toLowerCase());
		System.out.println(s1.toLowerCase());
		System.out.println(s2.toLowerCase());
		System.out.println(s9.toLowerCase());
	
		//toUpperCase()
		System.out.println(s7.toUpperCase());
		System.out.println(s1.toUpperCase());
		System.out.println(s2.toUpperCase());
		System.out.println(s9.toUpperCase());
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		//indexOf()
		
		System.out.println("Ans IndexOf:"+s7.indexOf("l"));
		System.out.println(s7.indexOf("o"));
		
		//lastIndexOf()
		
	System.out.println(s7.lastIndexOf("l"));
	System.out.println(s7.lastIndexOf("o"));
	
	System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
	   //substring()
	
	System.out.println(s7.substring(6));
	System.out.println(s8.substring(0, 5));
	
	
	   //charAt()
	System.out.println(s8.charAt(5));
	System.out.println(s1.charAt(3));
	System.out.println(s2.charAt(1));
	
	//split()
	String s10="Th@is i@s my f@irst c@la@ss";
	
	System.out.println(s10.split("\\@"));
	System.out.println(Arrays.toString(s10.split("\\@")));
	
	//replace()
	System.out.println(s10.replace("s", "n" ));
	
	//replaceall()
	System.out.println(s10.replaceAll("Th@is i@s my f@irst c@la@ss","My Class"));

	String s11="This is my first class";
	
	System.out.println(s11.replaceAll("This is my first class","My Java" ));
	
	
	}
		
	
}
