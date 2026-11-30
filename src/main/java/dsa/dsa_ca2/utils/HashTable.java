package dsa.dsa_ca2.utils;

import java.util.Comparator;

public class HashTable<T extends Comparable<T>> {
    private LinkedList<T>[] array;

    public HashTable(int size){
        array = (LinkedList<T>[]) new Object[size];
        for(int i=0; i< array.length;i++){
            array[i] = new LinkedList<T>();
        }
    }

    public LinkedList<T>[] getArray() {
        return array;
    }

    public LinkedList<T> getList(int i){
        return array[i];
    }

    public LinkedList<T> getList(T item){
        return array[item.hashCode()];
    }

    public void setArray(LinkedList<T>[] array) {
        this.array = array;
    }

    // adds item to appropriate bucket based on hashcode
    // & returns offset of new item from head of linked list at that location
    public int add(T item){
        return array[item.hashCode()].add(item).size()-1;
    }

    // removes item & returns that item, null if nf
    public T remove(T item){
        int hc = item.hashCode();
        array[hc].quickSort(0, array[hc].size()-1);
        int idx = array[hc].binarySearch(item);
        return idx>=0 ? array[hc].delete(idx) : null;
    }

    // quicksorts each separate chain using the provided comparator
    public void quickSort(Comparator<T> c){
        for (int i = 0; i < array.length; i++) {
            array[i].quickSort(c, 0, array[i].size()-1);
        }
    }

    // concatenates all items into one list & returns quicksorted "all" list
    public LinkedList<T> getAllQSorted(Comparator<T> c){
        LinkedList<T> list = getAll();
        return list.quickSort(c, 0, list.size()-1);
    }

    public LinkedList<T> getAllQSorted(){
        return getAllQSorted(Comparable::compareTo);
    }

    // concatenates all items into one list
    public LinkedList<T> getAll(){
        if(array==null) return null;
        LinkedList<T> list = array[0];
        for(int i=1; i< array.length;i++){
            list.add(array[i]);
        }
        return list;
    }

    // basic search
    // returns offset from head of appropriate chain
    public int find(T item){
        int hc = item.hashCode();
        int i=0;
        for(T t : array[hc]){
            if(t.equals(item)) return i;
            i++;
        }
        return -1;
    }
}
