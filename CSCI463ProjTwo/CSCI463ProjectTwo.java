/**
 * CSCI463ProjectTwo: Use MyStack and MyQueue to write a project that check if a sentence is palindrom
 * 
 * @author Taylor Davis
 * @version 6/19/2023
 */
import java.util.Scanner;

public class CSCI463ProjectTwo
{
    public static void main(String [] args)
    {
        Scanner input = new Scanner(System.in);
        String sentence;
        String again;
        do{
            System.out.println("Enter a sentence, I will tell you if it is a palindrome: ");
            sentence = input.nextLine();
            if(isPalindrome(sentence))
                System.out.println("\"" + sentence + "\" is a palindrome!");
            else
                System.out.println("\"" + sentence + "\" is not a palindrome!");
            System.out.println("Do you want another test (\"YES\" or \"NO\"): ");
            again = input.nextLine();
        }while(again.equalsIgnoreCase("YES"));
        
    }
    
    /**
     * isPalindrom returns true if the given String is a palindrom
     * @
     */
    public static boolean isPalindrome(String sentence)
    {
        // declare a MyStack s
        MyStack<Character> stack = new MyStack();
        
        // declare a MyQueue q
        MyQueue<Character> queue = new MyQueue();
        
        for(int i = 0; i < sentence.length(); i++)
        {
            char c = Character.toUpperCase(sentence.charAt(i));
            
            // if ith character in sentence is a letter:
            if(Character.isLetter(c)){
                // convert to upper case and push it into s and q:
                stack.push(c);
                queue.push(c);
            }
        }
        
        while(!stack.isEmpty()){
            // if the front of the queue not match the top of stack:
            if((stack.peek()).compareTo(queue.peek()) != 0 ){
                // return false
                return false;
            }
            // pop out top of the stack and front of the queue:
            stack.pop();
            queue.pop();
        }
        return true;
    }
    
   
}
