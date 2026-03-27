/**
 * class MyQueue implemented using ArrayList. The index 0 element is the front of the queue
 * The last element of the queue has index tail
 * @author Taylor Davis
 * @version 6/19/2923
 */
import java.util.ArrayList;

public class MyQueue<E>
{
    private ArrayList<E> list; // hold the elements in queue
    private int tail; // index of the last element in queue
    
    /**
     * constructor construct an empty queue
     */
    public MyQueue()
    {
        list = new ArrayList<E>(); // Creates new ArrayList
        tail = 0; // Initializes tail
    }
    
    /**
     * isEmpty return true if the queue is empty; false otherwise
     * @return true if the queue is empty; false otherwise
     */
    public boolean isEmpty()
    {
       return list.isEmpty(); // Uses isEmpty ArrayList method to return true if list is empty
    }
    
    /**
     * size return the size of the queue
     * @return the number of elements in queue
     */
    public int size()
    {
        return list.size(); // Uses size ArrayList method to return size of list
    }
    
    /**
     * peek return the front element of the queue
     * @return the front element of the queue. If the queue is empty, return null
     */
    public E peek()
    {
        return list.get(0); // Uses get ArrayList method at index 0 to retrieve element at front of queue/list
    }
    
    /**
     * pop remove the front element of the queue
     */
    public void pop()
    {
        list.remove(0); // Uses remove ArrayList method at index zero to remove front element of queue/list, pushing elements left
    }
    
    /**
     * push push a new element to the queue
     */
    public void push(E item)
    {
        list.add(item); // Uses add ArrayList method to add item to queue/list, item is added at end of queue/list
        tail++;
    }
}
