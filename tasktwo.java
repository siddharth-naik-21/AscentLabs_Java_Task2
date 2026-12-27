
import java.util.Scanner;

public class tasktwo {
    public static void main(String[] args){
        //takes user input
        Scanner insert = new Scanner(System.in);
        System.out.println("Enter a statement/word: ");
        String name= insert.nextLine();
        String casse = name.toLowerCase();// coneverts every digit to lower case 
        casse = casse.replace(" ", ""); //replaces spaces to none
          
        System.out.println("\nThe word/sentence: "+name); // diplays word or sentence
        
        
        StringBuilder nameone = new StringBuilder(casse); //string builder 
        
        nameone.reverse();
    
        String reverse = nameone.toString(); // reverse ver of nameone
        System.out.println("The reverse version of the Statement is: "+nameone);
        
            
        if(casse.equalsIgnoreCase(reverse)){
          System.out.println("The given statement is a palindrome. ");
        }
        else
            System.out.println("The given statement is not a palindrome.");
        
        int counter = 0;
        System.out.println("Vowel identification(one by one letter)");
        for (int i = 0; i<casse.length();i++) {
            char ch = casse.charAt(i);
            if (ch =='a'||ch =='e'|| ch =='i'|| ch =='o'|| ch =='u') {
                System.out.println("The letter is a vowels");
                System.out.println("The vowel is: "+ch);
                counter++;
            }
            else
                System.out.println("The letters/statement is not a vowels");
        }
        System.out.println("No. of Vowels: "+counter);   
        String[] words = name.split("\\s+"); 
        String longest ="";

        for (int i = 0; i < words.length; i++) {
            if (words[i].length()>longest.length()) {
                 longest = words[i];
            }
        }
        System.out.println("Longest word: "+longest);
        System.out.println("Length of longest word:"+longest.length());

        
        
        System.out.println("          Analysis          ");
        
        System.out.println("The word/sentence: "+name); // diplays word or sentence
        System.out.println("length of word/sentence: "+name.length()); // length of word
        System.out.println("No. of Vowels: "+counter);
        System.out.println("Longest word: "+longest);
        System.out.println("Length of longest word:"+longest.length());
        insert.close();

    }
}
