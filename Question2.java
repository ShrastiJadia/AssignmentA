package AssignmentA;

import java.util.Arrays;
import java.util.Scanner;

public class Question2 
{
	static Scanner sc=new Scanner(System.in);
   public static boolean linearSearch(int[]arr)
   {
	   System.out.println("Enter element to be searched");
	   int element=sc.nextInt();
	   
	   for(int i=0;i<arr.length;i++)
	   {
		  if(arr[i]==element) 
		  {
			  return true;
		  }
	   }
	   return false;
   }
   public static int findMax(int[]arr)
   {
    int max=Integer.MIN_VALUE;
    
	   for(int i=0;i<arr.length;i++)
	   {
		  if(arr[i]>max) 
		  {
			  max=arr[i];
		  }
	   }
	   return max;
   }
   public static void countEvenOdd(int[]arr)
   {
    int even=0;
    int odd=0;
	   for(int i=0;i<arr.length;i++)
	   {
		  if(arr[i]%2==0) 
		  {
			  even++;
		  }
		  else {
			  odd++;
		  }
	   }
	   System.out.println("Even count is"+ even);
	   System.out.println("Odd count is"+ odd);

   }
   public static void deletion(int[]arr)
   {
	   System.out.println("enter the element tobe deleted in the array");
	   int element=sc.nextInt();
	   int pos=-1;
	   
   
	   for(int i=0;i<arr.length;i++)
	   {
		  if(arr[i]==element) 
		  {
			  pos=i;
			  break;
		  }
	   }
	   if(pos==-1)
	   {
		   System.out.println("element not found");
	   }
	   else {
		   for(int i=pos;i<arr.length-1;i++)
		   {
			   arr[i]=arr[i+1];
			   
		   }
	   for (int i = 0; i < arr.length - 1; i++) {
            System.out.print(arr[i] + " ");
        }	  
		   }
	   
   }
   
   public static void insert(int [] arr)
   {
	   System.out.println("element to be inserted");
	   int element=sc.nextInt();
	   int arr1[] =Arrays.copyOf(arr, arr.length+1);
	   arr1[arr.length]=element;
	   System.out.println(Arrays.toString(arr1));
	   
   }
   public static void binarySearch(int[]arr)
   {
	   System.out.println("Enter element to be searched");
	   int element=sc.nextInt();
	   int low=0;
	   int high =arr.length-1;
	   boolean found=false;
        while(low<high)	 
        {
        	int mid=low+high/2;
         if(arr[mid]==element) 
        	 {
			System.out.println("element found at"+ (mid));
			found=true;
			break;
		 }
         else if(arr[mid]<element)
         {
        	 low=mid+1;
         }
         else {
        	 high=mid-1;
         }
	   }
        if(!found)
        {
        	System.out.println("element not found");
        }
   }
     public static void insertionSort(int []arr)
     {
    	   for(int i=1;i<arr.length;i++)
    	   {
    		   int key=arr[i];
    		   int j=i-1;
    		   while(j>=0 && arr[j]>key)
    		   {
    			   arr[j+1]=arr[j];
    			   j--;
    		   }
    		   arr[j+1]=key;
    	   }
    	   System.out.println(Arrays.toString(arr));
     }
	public static void main(String[] args) 
	{
   Scanner sc=new Scanner(System.in);
   System.out.println("enter size of array");
   int size=sc.nextInt();
   System.out.println("enter elements of array");
   int arr[] =new int[size];
   for(int i=0;i<size;i++)
   {
	   arr[i]=sc.nextInt();
	   
   }
 System.out.println(linearSearch(arr));
 System.out.println("Maximum value is"+findMax(arr));
   countEvenOdd(arr);
   deletion(arr);
   insert(arr);
   binarySearch(arr);
   insertionSort(arr);
	}
    
}
