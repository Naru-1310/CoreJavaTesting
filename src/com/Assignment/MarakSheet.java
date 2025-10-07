package com.Assignment;

public class MarakSheet {

	public static void main(String[] args) {

	
		String name="Ram";
		System.out.println("Student Name is:"+name);
		
		int marathi=101;
		int english=78;
		int history=90;
		
		
		int total = marathi+english+history;
		
		System.out.println("marathi:"+marathi);
		System.out.println("english:"+english);
		System.out.println("History:"+history);
		System.out.println("Total:"+total);
		
		if(marathi>100||english>100||history>100)
		{
			System.out.println("Not accepted");
		}
		else
		if(marathi<35||english<35||history<35)
		{
			System.out.println("Ram you have faild in the exam \"\"\"very very bad\"\"\"");
		}
		else
		if(total>=224)
		{
		System.out.println("Ram you have Passed exam in \"Distionction\" Congrguletion!!!");	
		}else
		if(total>=179)
		{
		System.out.println("Ram You have Passed exam In \"First Class\" Congrguletion!!!");	
		}else
		if(total>=149)
		{
	    System.out.println("Ram you Have Passed exam in \"Second class\" congraguletion!!!");
		}else
		if(total>=104)
		{
			System.out.println("Ram you have passed in exam \"pass class\" Needs lot of Improvement!!!");
		}
		else
			
		{
			System.out.println("Ram you Have faild in the exam very very Bad");
		}
		
	//----------------------------------------------------------------------------------------------	
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		int s=12;
		
		for(int z=0;z<=12;z+=2)
		{
		System.out.println(z);	
		}
		
		
		
	}
}

