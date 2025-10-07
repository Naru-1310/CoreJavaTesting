package com.DataTypes;

public class ByteExample {
	
	
	static Byte bytevariable;
    public static void main(String[] args) {
	
    System.out.println("The defualt value of Bytevaribale is:"+bytevariable);	
    bytevariable=40;
    System.out.println("The actual Value Is:"+bytevariable);
    
   System.out.println(Byte.SIZE/8+"Byte");
   System.out.println(Byte.MIN_VALUE);
   System.out.println(Byte.MAX_VALUE);
   }
}
