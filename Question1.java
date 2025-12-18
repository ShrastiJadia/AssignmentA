package AssignmentA;

import java.util.Scanner;

public class Question1 
{
  public static int sum(int a,int b)
  {
	 return a+b;
  }
  public static int divide(int a, int b)
  {
	  return a/b;
  }
  
  public static int subtraction(int a, int b)
  {
	  return a-b;
  } 
  public static int multiplication(int a, int b)
  {
	 return a*b;
	
  }
  public static int  remainder(int a, int b)
  {
	  return a%b;
	  
  }
  public static void square(int a, int b)
  {
	  int c=a*a;
	  int d=b*b;
	  
	  System.out.println("Sqaure of first number"+c);
	  System.out.println("Sqaure of second number"+d);
  }
  public static void cube(int a, int b)
  {
	  int c=a*a*a;
	  int d=b*b*b;
	  
	  System.out.println("Cube of first number"+c);
	  System.out.println("Cube of second number"+d);
	  
  }
  public static void absolute(int a, int b)
  {
	  
	  
	  System.out.println("absoulte value of first number"+Math.abs(a));
	  System.out.println("absolute value of second number"+Math.abs(b));
	  
  }
  
	public static void main(String[] args) 
	{
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter first value");
     int num1=sc.nextInt();
     System.out.println("Enter second value");
     int num2=sc.nextInt();
     
     System.out.println("addition" + " "+sum(num1, num2));
     System.out.println("division"+" "+ divide(num1, num2));
     System.out.println("Multiplication"+" "+ multiplication(num1, num2));
     System.out.println("Substraction"+" "+ subtraction(num1, num2));
     System.out.println("remainder"+ " "+remainder(num1, num2));
     square(num1, num2);
     cube(num1, num2);
     absolute(num1, num2);
     
	}

}
