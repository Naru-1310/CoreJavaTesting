package com.Arrays;

public class MultidimensionaalArrays {
	
      public static void main(String[] args) {
    
    //Datatype arrayname[row][column]=new Datatype[size][size]; 
	
    String array1[][]=new String[2][2];	  
    
    //0,1 -->00, 01,10,11,
    //0.1.2 -->00, 01,10,11,12,21,22,20,02
    //0,1,2,3 -->00,01, 10,11,20,21,22,02,12,03,30,32,31,13,23,33,
    
    
    array1[0][0]="Hydrabad";
    array1[0][1]="Telangana";
    array1[1][0]="Ameerpeth";
    array1[1][1]="Live tech";
    
    System.out.println(array1[0][0]);
    System.out.println(array1[0][1]);
    System.out.println(array1[1][0]);
    System.out.println(array1[1][1]);
    
    System.out.println("@@@@@@@");
    
    for(int i=0;i<2;i++)
    {
    for(int j=0;j<2;j++)
    {
    	System.out.println(array1[i][j]);
    }
    }
    
    
	}
}
