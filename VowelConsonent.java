/* 
Q4)Write a program to count vowels and consonants in a
String.

Ans:-*/
import java.util.Scanner;
	public class VowelConsonent
    {

	public static void main(String[] args)
    {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a string: ");
        	String str = sc.nextLine();
        	int vowels = 0, consonants = 0;
       	 str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) 
        {
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') 
            {
                if (ch == 'a' || ch == 'e' || ch == 'i' || 
                    ch == 'o' || ch == 'u') 
                {
                    vowels++;
                } 
                else 
                {
                    consonants++;
                }
            }
        }
          System.out.println("Vowel :"+vowels+"\nConsonent :"+consonants);
        
    }
}
