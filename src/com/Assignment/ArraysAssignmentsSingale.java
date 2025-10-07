package com.Assignment;

public class ArraysAssignmentsSingale {

	public static void main(String[] args) {
		
		//Datatypes arrayname[row]=new Datatype[size]
		
		int students[]=new int[5];
		
		students[0]=67;
		students[1]=76;
		students[2]=87;
		students[3]=56;
		students[4]=87;
		
		System.out.println("Marks of 5 student:");
		for(int i=0;i<5;i++)
		{
			System.out.println("student"+(i+1)+":"+students[i]);
		}
	}

}
