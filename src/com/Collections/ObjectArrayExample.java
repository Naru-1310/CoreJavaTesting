package com.Collections;

public class ObjectArrayExample {

	public static void main(String[] args) {
		
	
		Object array1[]=new Object[4];

		
		array1[0]=40;
		array1[1]=87.5;
		array1[2]="N";
		array1[3]="joshi";
		
		for(int i=0;i<4;i++)
		{
			System.out.println(array1[i]);
		}
		System.out.println("@@@@@@@@@@@@@@@@@@");
		for(int i=0;i<=3;i++)
		{
			System.out.println(array1[i]);
		}
		System.out.println("@@@@@@@@@@@@@@@@@");
		for(int i=0;i<array1.length;i++)
		{
			System.out.println(array1[i]);
		}
		System.out.println("@@@@@@@@@@@@@@@@");//enhanced for loop
		for(Object index:array1)
		{
			System.out.println(index);
		}
	}

}
