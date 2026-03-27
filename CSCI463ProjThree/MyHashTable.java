
/**
 * class MyHashTable. A simple HashTable. Handle collision by chain
 * 
 * @author Taylor Davis
 * @version 6/25/2023
 */
import java.util.ArrayList;

public class MyHashTable<K extends Comparable<K>, V>
{
    private ArrayList<MyHashEntry<K, V>> table;
    private int count; // how many elements in table
    
    /**
     * Constructor. Constructor an empty MyHashTable with given number of Buckets
     * @param tableSize The number of Buckets of the table
     */
    public MyHashTable(int tableSize){
        count = 0; // initialize count to 0
        table = new ArrayList<MyHashEntry<K, V>>(tableSize); // create new HasEntry with an ArrayList given tableSize
        for(int i = 0; i < tableSize; i++){
            table.add(null); // initializes every bucket as null linked list
        }
    }
    
    /**
     * constructor. Construct an empty MyHashTable with capacity 10 buckets
     */
    public MyHashTable(){
        this(10); // replace java default constructor
    }
    
    /**
     * get the number of elements in the table
     * @return the number of elements in the table
     */
    public int size(){
        return count;
    }
    
    /**
     * clear the table
     */
    public void clear(){
        for(int i = 0; i < table.size(); i++){
            table.set(i, null); // set each bucket to refer to a null linked list
        }
        count = 0;
    }
    
    /**
     * get the value with given key.
     * @param key The given key
     * @return the value that have the key matches the given key. If no such a value, return null
     */
    public V get(K key){
        int hashValue = key.hashCode()%table.size(); // which bucket it goes in
        
        if(hashValue < 0 ){ // if hashCode is negative
            hashValue += table.size();
        }
        
        if(table.get(hashValue) == null){
            return null; // key not in table
        }
        
        // Else: there's a linked list for elements with same hash value
        MyHashEntry<K, V> hashEntry = table.get(hashValue);
        
        while(hashEntry != null && hashEntry.getKey().compareTo(key) != 0 ){
            // search thru linked list to find element w/key
            hashEntry = hashEntry.getNext();
        }
        
        if(hashEntry == null){
            // no match after searching thru list
            return null;
        }
        
        return hashEntry.getValue();
    }
    
    /**
     * insert (key, value) pair into the table
     * @param key The key of the pair
     * @param value The value of the pair
     */
    public void insert(K key, V value){
        int hashValue = key.hashCode()%table.size(); // which bucket it goes in
        
        if(hashValue < 0 ){ // if hashCode is negative
            hashValue += table.size();
        }
        
        if(table.get(hashValue) == null){
            // add first to bucket
            table.set(hashValue, new MyHashEntry<K, V>(key, value));
            count++;
            return; // continue adding
        }
        
        MyHashEntry<K, V> hashEntry = table.get(hashValue);
        
        // If bucket isn't empty, find if key already exists
        while(hashEntry.getNext() != null && hashEntry.getKey().compareTo(key) != 0 ){
            // search thru linked list to find element w/key
            hashEntry = hashEntry.getNext();
        }
        
        if(hashEntry.getKey().compareTo(key) == 0){
            // overide old value if key exists
            hashEntry.setValue(value);
        }
        else{
            // if key doesn't exist, add new entry
            hashEntry.setNext(new MyHashEntry<K, V>(key, value));
        }
        count++;
    }
    
    /**
     * remove the value with given key from the table
     * @param key The given key
     * @return the value whose key matches the given key. If no such value, null is returned
     */
    public V remove(K key){
        int hashValue = key.hashCode()%table.size(); // which bucket it goes in
        
        if(hashValue < 0 ){ // if hashCode is negative
            hashValue += table.size();
        }
        
        if(table.get(hashValue) == null){
            // bucket is empty, so no item will have key
            return null;
        }
        
        // Get head of linked list
        MyHashEntry<K, V> hashEntry = table.get(hashValue);
        
        if(hashEntry.getKey().compareTo(key) == 0){
            // if head matches, remove head
            V value = hashEntry.getValue();
            table.set(hashValue, hashEntry.getNext());
            count--;
            return value;
        }
        
        // If bucket isn't empty, find if key already exists
        while(hashEntry.getNext() != null && hashEntry.getNext().getKey().compareTo(key) != 0 ){
            // search thru linked list to find element w/key
            hashEntry = hashEntry.getNext();
        }
        
        if(hashEntry.getNext() == null){
            return null;
        }
        
        MyHashEntry<K, V> removeEntry = hashEntry.getNext();
        
        // hashEntry is node before the one to be removed
        hashEntry.setNext(removeEntry.getNext());
        
        // update count
        count--;
        return removeEntry.getValue();
    }
    
    /**
     * check if the table is empty,i.e. no entry
     * @return true if the table holds no elements; false otherwise
     */
    public boolean isEmpty(){
        return count == 0;
    }
    
    /**
     * return a String representation of the table
     * @return a String representation of the table
     */
    public String toString(){
       String displayTable = ""; // string to be returned
       
       for(int i = 0; i < table.size(); i++){
           // If bucket is empty, no value is printed, else the bucket's value is printed
           if(table.get(i) == null)
               displayTable += "Bucket " + i + " : \n";
           else
               displayTable += "Bucket " + i + " : " + (table.get(i)).getValue() + "\n";
        }
        return displayTable;
    }
}
