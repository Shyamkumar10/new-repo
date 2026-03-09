

package practise.java;

import java.util.Scanner;

public class palindrome {
	
	public static void main(String[] args) {
	   String reverese="";
	   Scanner sc=new Scanner(System.in);
	   System.out.println("enter the string");
	   String orginal=sc.nextLine();
	   int length=orginal.length();
	   for(int i=length-1;i>=0;i--) {
		   reverese=reverese+orginal.charAt(i);
		  
		   
	   }
	   System.out.println(reverese);
	   if(orginal.equals(reverese)) {
		   System.out.println("palindrome");
	   }
	   else {
		   System.out.println("not a palindrome");
	   }
	}
	}