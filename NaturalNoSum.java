/* 
Q1)Write a program to find sum of n natural numbers.
Ans:-
*/import java.util.Scanner;
	public class NaturalNoSum
    {

		public static void main(String[] args)
        {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		int sum=0;
	
		 for (int i = 1; i <= n; i++) 
            {
           		 sum = sum + i;
	        }

     		   System.out.println("Sum of " + n + " natural numbers is: " + sum);
    	}
	}
 
    

