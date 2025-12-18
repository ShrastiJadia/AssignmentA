package AssignmentA;

import java.util.Scanner;

public class Question5 
{
	 static String name;
	    static int accNo;
	    static double balance;
	   public static void createAccount() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        balance = sc.nextDouble();

        System.out.println("Account created successfully!");
    }
	public static void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
	  public static void withdraw() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter amount to withdraw: ");
	        double amt = sc.nextDouble();

	        try {
	            if (amt > balance)
	                throw new Exception("Insufficient balance");
	            balance -= amt;
	            System.out.println("Please collect your cash.");
	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	public static void main(String[] args) 
	{
   createAccount();
   withdraw();
   checkBalance();
	}

}
