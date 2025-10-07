package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {

	public static void main(String[] args) {
		//List<Datatype> arrayListName=new ArrayList<>();
		
		List<Object>arrayList1=new ArrayList<>();

		arrayList1.add(40);
		arrayList1.add(67.8);
		arrayList1.add("L");
		arrayList1.add("LiveTech");
		
		for(int i=0;i<=3;i++)
		{
			System.out.println(arrayList1.get(i));
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		for(int i=0;i<4;i++)
		{
			System.out.println(arrayList1.get(i));
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		for(int i=0;i<arrayList1.size();i++)
		{
			System.out.println(arrayList1.get(i));
		}
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		for(int i=0;i<=3;i++)
		{
			System.out.println(arrayList1.get(i));
		}
		System.out.println("*****************");
		{
		for(Object index:arrayList1)
		{
			System.out.println(index);
		}
		}

	}
}
