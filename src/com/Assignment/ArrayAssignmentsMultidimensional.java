package com.Assignment;

public class ArrayAssignmentsMultidimensional {
	
    public static void main(String[] args) {
    	
	//Datatype arrayname[][]=new Datatype[][];
    
    int marks[][]=new int[3][3];// 3students and 3 subject
    
   
    marks[0][0]=56; marks[0][1]=90; marks[0][2]=87;
    marks[1][0]=34; marks[1][1]=65; marks[1][2]=72;
    marks[2][0]=85; marks[2][1]=94; marks[2][2]=67;
    
    System.out.println("Marks of 3 students in 3 subjects:");
    
    for(int i=0;i<marks.length;i++) 
    {
    System.out.print("student"+(i+1)+":");
    for(int j = 0; j < marks[i].length; j++)
    {
    	System.out.print(marks[i][j]+":");
    }
    System.out.println();
    }
  }
}
