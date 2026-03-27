/**
 * class MyStack: A stack class implemented by using ArrayList
 * All stack elements are stored in an ArrayList. The top element
 * has index top
 * 
 * @author Taylor Davis
 * @version 6/19/2023
 */
import java.util.ArrayList;

public class MyStack<E>
{
    private ArrayList<E> list; // used to store elements in stack
    private int top; // the index of top element
    
    /**
     * constructor construct an empty stack
     */
    public MyStack()
    {
        list = new ArrayList<E>(); // Creates new ArrayList
        top = 0; // Initializes index of top element
    }
    
    /**
     * push push a given element on the top of the stack
     */
    public void push(E item)
    {
        list.add(item); // Uses add ArrayList method to add item to top of stack/list
        top++;
    }
    
    /**
     * isEmpty return true if the stack is empty; false otherwise
     * @return true if the stack is empty; false otherwise
     */
    public boolean isEmpty()
    {
        return list.isEmpty(); // Uses isEmpty ArrayList method to return true is list isEmpty and false otherwise
    }
    
    /**
     * peek Return the top element
     */
    public E peek()
    {
       return list.get(size() - 1); // Uses get ArrayList method to return size - 1 of list, which is top of the stack
    }
    
    /**
     * pop Remove the top element from the stack. If the stack is empty,nothing happen
     */
    public void pop()
    {
       list.remove(size() - 1); // Uses remove ArrayList method to remove size - 1 index position of list, which is top of stack
    }
    
    /**
     * size return the size of the stack
     * @return number of elements in stack
     */
    public int size()
    {
        return list.size(); // Uses size ArrayList method to return size of list/stack
    }
}
