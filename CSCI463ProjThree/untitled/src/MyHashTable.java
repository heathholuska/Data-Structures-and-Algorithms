/**
 * Student Name: Heath Holuska
 * Date: 06/27/2025
 * CSCI 251 - Data Structures
 * Project 3 - Hash Table
 * This program implements a hash table with separate chaining for collision resolution.
 * It allows users to add, remove, and search for key-value pairs interactively.
 */


/**
 * class MyHashTable. A simple HashTable. Handle collision by chain
 *
 * @author Hongbiao Zeng
 * @version Nov 27, 2015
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
        count = 0;
        table = new ArrayList<MyHashEntry<K, V>>(tableSize);
        for(int i = 0; i < tableSize; i++) {
            table.add(null);// Initialize each bucket to null
        }
    }

    /**
     * constructor. Construct an empty MyHashTable with capacity 10 buckets
     */
    public MyHashTable(){
        this(10); // Set default bucket size to 10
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
        for (int i = 0; i < table.size(); i++) {
            table.set(i, null); // set each bucket to null
        }
    }

    /**
     * get the value with given key.
     * @param key The given key
     * @return the value that have the key matches the given key. If no such a value, return null
     */
    public V get(K key){
        int hashValue = key.hashCode()%table.size();
        if (hashValue < 0) {
            hashValue += table.size();
        }
        if(table.get(hashValue) == null) {
            return null;
        }
        MyHashEntry<K, V> hashEntry = table.get(hashValue);

        // Rewritten code provided by Dr. Zeng's instructional video - logic for search function was incorrect
        // Original logic returning null if the first entry did not match the key
        // Commenting out the original logic


        //while (hashEntry != null && hashEntry.getKey().compareTo(key) != 0) {
        //    hashEntry = hashEntry.getNext();
        while (hashEntry != null) {
            if (hashEntry.getKey().compareTo(key) == 0) {
                return hashEntry.getValue();
            }
            hashEntry = hashEntry.getNext();
        }
        return null;
        //if (hashEntry != null) return null;
        //return hashEntry != null ? hashEntry.getValue() : null;
        //return hashEntry.getValue();
        }


    /**
     * insert (key, value) pair into the table
     * @param key The key of the pair
     * @param value The value of the pair
     */
    public void insert(K key, V value) {
        int hashValue = key.hashCode() % table.size();
        System.out.println(hashValue);
        if (hashValue < 0) {
            hashValue += table.size();
        }
        if (table.get(hashValue) == null) {
            table.set(hashValue, new MyHashEntry<K, V>(key, value));
            count++;
            return;
        }
        MyHashEntry<K, V> hashEntry = table.get(hashValue);
        MyHashEntry<K, V> prev = null;

        while (hashEntry != null) {
            if (hashEntry.getKey().compareTo(key) == 0) {
                hashEntry.setValue(value); // Update value if key already exists
                return;
            }
            prev = hashEntry;
            hashEntry = hashEntry.getNext();
        }
        // If we reach here, the key does not exist, so we add a new entry
        prev.setNext(new MyHashEntry<K, V>(key, value));
        count++;
    }
        //if (hashEntry.getKey().compareTo(key) == 0 ) {
         //   hashEntry.setValue(value);
        //}


    /**
     * remove the value with given key from the table
     * @param key The given key
     * @return the value whose key matches the given key. If no such value, null is returned
     */
    public V remove(K key) {
        int hashValue = key.hashCode() % table.size();
        if (hashValue < 0) {
            hashValue += table.size();
        }
        if (table.get(hashValue) == null) {
            return null;
        }
        MyHashEntry<K, V> hashEntry = table.get(hashValue);
        if (hashEntry.getKey().compareTo(key) == 0) {
            V value = hashEntry.getValue();
            table.set(hashValue, hashEntry.getNext());
            count--;
            return value;
        }


        while (hashEntry.getNext() != null && hashEntry.getNext().getKey().compareTo(key) != 0) {
            hashEntry = hashEntry.getNext();
        }
        if (hashEntry.getNext() == null) {
            return null;
        }
        MyHashEntry<K, V> removeEntry = hashEntry.getNext();

        hashEntry.setNext(removeEntry.getNext());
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
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < table.size(); i++) {
            MyHashEntry<K, V> entry = table.get(i);
            if (entry != null) {
                sb.append("Bucket ").append(i).append(": ");
                while (entry != null) {
                    sb.append("(").append(entry.getKey()).append(", ").append(entry.getValue()).append(") ");
                    entry = entry.getNext();
                }
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
