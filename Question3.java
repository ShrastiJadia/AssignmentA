package AssignmentA;

import java.util.Scanner;

public class Question3 
{
	public static void display(int[][] a, int r, int c) {
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
	}
	static void addition(int[][] a, int[][] b, int r, int c) {
        int[][] sum = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("Addition Result:");
        display(sum, r, c);
    }
	public  static void subtraction(int[][] a, int[][] b, int r, int c) {
	        int[][] sub = new int[r][c];
	        for (int i = 0; i < r; i++) {
	            for (int j = 0; j < c; j++) {
	                sub[i][j] = a[i][j] - b[i][j];
	            }
	        }
	        System.out.println("Subtraction ");
	        display(sub, r, c);
	    }
	  static void multiplication(int[][] a, int[][] b, int r1, int c1, int c2) {
	        int[][] mul = new int[r1][c2];

	        for (int i = 0; i < r1; i++) {
	            for (int j = 0; j < c2; j++) {
	                for (int k = 0; k < c1; k++) {
	                    mul[i][j] += a[i][k] * b[k][j];
	                }
	            }
	        }
	        System.out.println("Multiplication Result:");
	        display(mul, r1, c2);
	    }
	  public static void transpose(int[][]arr,int r,int c)
	  {
		  System.out.println("Transpose Matrix");
		  for(int j=0;j<c;j++)
		  {
			  for(int i=0;i<r;i++)
			  {
				  System.out.print(arr[i][j]+" ");
			  }
			  System.out.println();
		  }
	  }
   public static void checkSquare(int r,int c)
   {
	  if(r==c)
	  {
		  System.out.println("Matrix is square matrix");
	  }
	  else 
	  {
		  System.out.println("Matrix is not a square matrix");
      }
	  
   }
   public static void checkDiagonal(int[][]a, int n)
   {
	   boolean diagonal=true;
	   for(int i=0;i<n;i++)
	   {
		   for(int j=0;j<n;j++)
		   {
			   if(i!=j && a[i][j]!=0)
			   {
				   diagonal=false;
				   break;
			   }
		   }
	   }
	   if(diagonal)
	   {
		   System.out.println("Matrix is diagonal matrix");
	   }
	   else {
		   System.out.println("Matrix is not diagonal matrix");
	   }
   }
   static void checkIdentity(int[][] a, int n) {
       boolean identity = true;

       for (int i = 0; i < n; i++) {
           for (int j = 0; j < n; j++) {
               if ((i == j && a[i][j] != 1) || (i != j && a[i][j] != 0)) {
                   identity = false;
                   break;
               }
           }
       }

       if (identity)
           System.out.println("Matrix is an Identity Matrix");
       else
           System.out.println("Matrix is NOT an Identity Matrix");
   }
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		 System.out.print("Enter rows and columns: ");
	        int r = sc.nextInt();
	        int c = sc.nextInt();
    System.out.println("Enter first array");
	        int[][] A = new int[r][c];
	        
		 for (int i = 0; i < r; i++) {
	            for (int j = 0; j < c; j++) {
	                A[i][j] = sc.nextInt();
	            }
	        }
		 System.out.println("Enter second array");
		 int[][] B = new int[r][c];
		 for (int i = 0; i < r; i++) {
	            for (int j = 0; j < c; j++) {
              B[i][j] = sc.nextInt();
	            }
        }
		 addition(A, B, r, c);
		 transpose(A, r, c);
		 multiplication(A, B, r, c, c);
		 
		 subtraction(A, B, r, c);
		checkSquare(r,c); 
		checkDiagonal(A, c);
		checkIdentity(A, c);

	}

}
