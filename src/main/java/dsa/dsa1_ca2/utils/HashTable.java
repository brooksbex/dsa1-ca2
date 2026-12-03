package dsa.dsa1_ca2.utils;

import javafx.util.Callback;

import java.util.Comparator;

public class HashTable<T extends Comparable<T>> {
    private LinkedList<T>[] array;
    private int itemCount = 0;

    public HashTable(int size){
        array = new LinkedList[size];
        for(int i=0; i< array.length;i++){
            array[i] = new LinkedList<T>();
        }
    }

    public int getItemCount(){return itemCount;}

    public LinkedList<T>[] getArray() {
        return array;
    }

    public LinkedList<T> getList(int i){
        return array[i];
    }

    public LinkedList<T> getList(T item){
        if(array==null||array.length==0||item==null) return null;
        return array[item.hashCode()%array.length];
    }

    public void setList(int i, LinkedList<T> list){array[i]=list;}
    public void setList(T item, LinkedList<T> list){
        if(item==null) return;
        array[item.hashCode()% array.length]=list;}

    public void setArray(LinkedList<T>[] array) {
        this.array = array;
    }

    // adds item to appropriate bucket based on hashcode
    // & returns offset of new item from head of linked list at that location, -1 if item is null
    public int add(T item){
        if(item!=null){
            itemCount++;
            return array[item.hashCode()%array.length].add(item).size()-1;
        }
        return -1;
    }

    public int prepend(T item){
        if(item!=null){
            itemCount++;
            return array[item.hashCode()%array.length].prepend(item);
        }
        return -1;
    }

    // removes item & returns that item, null if nf
    public T remove(T item){
        if(array==null||array.length==0||item==null) return null;
        int hc = item.hashCode()%array.length;
        array[hc].quickSort(0, array[hc].size()-1);
        int idx = array[hc].binarySearch(item);
        if(idx>=0){
            itemCount--;
            return array[hc].delete(idx);
        }
        return null;
    }

    // quicksorts each separate chain using the provided comparator
    public void quickSort(Comparator<T> c){
        if(c==null) return;
        for (int i = 0; i < array.length; i++) {
            array[i].quickSort(c, 0, array[i].size()-1);
        }
    }

    // concatenates all items into one list & returns quicksorted "all" list
    public LinkedList<T> getAllQSorted(Comparator<T> c){
        if(array==null||array.length==0||c==null) return null;
        LinkedList<T> list = getAll();
        return list.quickSort(c, 0, list.size()-1);
    }

    public LinkedList<T> getAllQSorted(){
        return getAllQSorted(Comparable::compareTo);
    }

    // concatenates all items into one list
    public LinkedList<T> getAll(){
        if(array==null||array.length==0) return null;
        LinkedList<T> list = new LinkedList<>();
        for (LinkedList<T> ts : array) {
            list.add(ts);
        }
        return list;
    }

    // basic linear search
    // returns offset from head of appropriate chain, -1 if nf
    public int find(T item){
        if(array==null||array.length==0||item==null) return -1;
        int hc = item.hashCode()%array.length;
        int i=0;
        for(T t : array[hc]){
            if(t.equals(item)) return i;
            i++;
        }
        return -1;
    }

    // returns offset from head of appropriate chain (or the negative of where it would be, if nf)
    public int binarySearch(T item){
        if(array==null||array.length==0||item==null) return -1;
        int hc = item.hashCode()%array.length;
        return array[hc].binarySearch(item);
    }
}
