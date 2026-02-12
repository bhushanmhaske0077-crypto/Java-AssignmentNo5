/*
Q5)Write a program to count words in a sentence.

Ans:-*/
import java.util.Scanner;
	public class CountWord 
    {
   		 public static void main(String[] args) 
		 {

      		  Scanner sc = new Scanner(System.in);
        		  System.out.print("Enter a sentence: ");
                      String str = sc.nextLine();

                     String[] words = str.trim().split("\\s+");
      		  int count = words.length;
      		  System.out.println("Number of words: " + count);
 	     }
    }