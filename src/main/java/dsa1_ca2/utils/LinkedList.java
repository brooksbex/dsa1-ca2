package dsa1_ca2.utils;

// used exclusively for converting
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.Comparator;
import java.util.Iterator;

public class LinkedList<T extends Comparable<T>> implements Iterable<T> {
    private Node<T> head, tail = null;
    private int size=0;

    public int size(){
        return size;
    }

    private void adjustSize(int increment){
        if (size+increment>=0){
            size += increment;
        } else size=0;
    }

    public Node<T> getHead() {
        return head;
    }

    public T getFirst(){return head==null ? null : head.getData();}

    public Node<T> getTail() {
        return tail;
    }

    public T getLast(){return tail==null ? null : tail.getData();}

    public void setHead(Node<T> head) {
        this.head = head;
    }

    public void setTail(Node<T> tail) {
        this.tail = tail;
    }

    // inserts item at position and returns length, -1 if unsuccessful
    public int add(int position, T item){
        Node<T> nn = new Node<T>(item);
        if(size==0) {
            head = tail = nn;
            return ++size;
        } else if(position==0&&size>0){
            return prepend(item);
        } else if(position==size-1){
            return add(item).size();
        }

        if(!Utilities.isValidIndex(this, position)) return -1;

        Node<T> tmp = getNode(position-1);

        tmp.getNext().setPrev(nn);
        nn.setNext(tmp.getNext());
        nn.setPrev(tmp);
        tmp.setNext(nn);

        return ++size;
    }

    // appends item to end and returns length, -1 if unsuccessful
//    public int add(T item){
//        Node<T> nn = new Node<T>(item);
//        if(size==0){head=tail=nn;} else {
//            nn.setPrev(tail);
//            tail.setNext(nn);
//            tail=nn;
//            return ++size;
//        }
//        return -1;
//    }

    // adds item & returns list to allow recursive adding in one line
    public LinkedList<T> add(T item){
            Node<T> nn = new Node<T>(item);
            if(size==0){head=tail=nn;} else {
                nn.setPrev(tail);
                tail.setNext(nn);
                tail=nn;
            }
            size++;
            return this;
    }

//    public LinkedList<T> add(LinkedList<T> list){
//        if(list.size!=0 && list.head!=null){
//            tail.setNext(list.head);
//            list.head.setPrev(tail);
//            tail=list.tail;
//            adjustSize(list.size);
//        }
//        return this;
//    }

    public LinkedList<T> add(LinkedList<T> list){
        for(T t : list){
            add(t);
        }
        return this;
    }

    // prepends item to start & returns length, -1 if unsuccessful
    public int prepend(T item){
        Node<T> nn = new Node<T>(item);
        if(size==0){
            head=tail=nn;
            return ++size;
        }
        nn.setNext(head);
        head.setPrev(nn);
        head=nn;
        return ++size;
    }

    // removes Node and returns its data at position, null if unsuccessful
    public T delete(int position){
        if(!Utilities.isValidIndex(this, position)){
            return null;
        }
        if (position==0) { return shift();} else if (position==size-1||position==size) { return pop();}

        Node<T> tmp = getNode(position);
        if(size==1){head=tail=null;}
        else {
            tmp.getPrev().setNext(tmp.getNext());
            tmp.getNext().setPrev(tmp.getPrev());
        }
        adjustSize(-1);
        return tmp.getData();
    }

    // removes & returns first occurrence of item, null if not found
    public T delete(T item){
        return delete(find(item));
    }

    // replaces data of node at index with input and returns previous data of that node (for verification purposes)
    public T replace(int index, T item){
        Node<T> node = getNode(index);
        if(node==null) return null;
        T data = node.getData();
        node.setData(item);
        return data;
    }

    // swaps data of 2 nodes
    public void swap(int a, int b){
        replace(b, replace(a, get(b)));
    }

    // removes & returns tail item, null if unsuccessful
    public T pop(){
        if(size==0) return null;
        Node<T> tmp = tail;
        if(size==1) head=tail = null; else {
            tail = tail.getPrev();
            tail.setNext(null);}
        adjustSize(-1);
        return tmp!=null ? tmp.getData() : null;
    }

    // removes & returns head item, null if unsuccessful
    public T shift(){
        if(size==0) return null;
        Node<T> tmp = head;
        if(size==1) head=tail = null; else {
        head = head.getNext();
        head.setNext(null);}
        adjustSize(-1);
        return tmp!= null ? tmp.getData() : null;
    }

    // returns data from Node at position, null if not found
    public T get(int position){
        Node<T> node = getNode(position);
        return node==null? null : node.getData();
    }

    // returns Node at position, null if not found
    public Node<T> getNode(int position){
        if(position==0) return head;
        if(position==size-1) return tail;
        if(!Utilities.isValidIndex(this, position)) return null;
        boolean reversed = position > size/2;
        Node<T> tmp = reversed ? tail : head;
        int i = 0;
        if(reversed){
            i = size-1;
            while(i>position && tmp.getPrev()!=null){
                tmp = tmp.getPrev();
                i--;
            }
        } else {
            while(i<position && tmp.getNext()!=null){
                tmp = tmp.getNext();
                i++;
            }
        }

        return tmp;
    }

    // returns offset from head of first occurrence of item in list, -1 if not found
    public int findIgnoreCase(T item){
        if(head==null) return -1;
        CIterator<T> it = new CIterator<T>(head);
        int i = 0;
        while(it.hasNext()){
            T tmp = it.next();
            if(item instanceof String && tmp instanceof String){
                if(((String) item).equalsIgnoreCase((String) tmp)) return i;
            } else if(tmp.equals(item)){return i;}
            i++;
        }
        return -1;
    }

    public int find(T item){
        if(head==null) return -1;
        CIterator<T> it = new CIterator<T>(head);
        int i = 0;
        while(it.hasNext()){
            if(it.next().equals(item)){return i;}
            i++;
        }
        return -1;
    }

    // returns whether an element exists in list
    public boolean contains(T item){
        return find(item)!=-1;
    }

    // Required to implement Iterable interface
    @Override public Iterator<T> iterator() {return new CIterator<T>(head);}

    public String toString(){
        CIterator<T> it = (CIterator<T>) this.iterator();
        String str = "";
        while(it.hasNext()){
            T tmp = it.next();
            str += it.hasNext() ? tmp.toString() + ", " : tmp.toString();
        }
        return str;
    }

    // converting observable list <-> custom linked list for display in tables & maintenance of stored data

    public ObservableList<T> customListToObservable() {
        java.util.List<T> objects = new java.util.ArrayList<>(1);
        CIterator<T> it = (CIterator<T>) iterator();
        while (it.hasNext()) {
            T tmp = it.next();
            objects.add(tmp);
        }
        return FXCollections.observableList(objects);
    }

    public LinkedList<T> obsListToCustom(ObservableList<T> obsList) {
        LinkedList<T> linkedList = new LinkedList<T>();
        Iterator<T> it = obsList.iterator();
        T tmp = it.next();
        while (it.hasNext() && tmp != null) {
            linkedList.add(tmp);
            tmp = it.next();
        }
        return linkedList;
    }

    // quicksorts the list using the provided comparator
    public LinkedList<T> quickSort(Comparator<T> c, int lowIdx, int highIdx) {
        if(lowIdx<0) lowIdx=0;
        if(highIdx>size-1) highIdx=size-1;
        if(Math.abs(highIdx-lowIdx)==0) return this;
        if(lowIdx>highIdx){
            int tmp = highIdx;
            highIdx=lowIdx;
            lowIdx=tmp;
        }

        int leftIdx = lowIdx;
        int rightIdx = highIdx;
        T pivot = get(lowIdx+(highIdx-lowIdx)/2);
        while(leftIdx<=rightIdx){
            while(Utilities.isValidIndex(this, leftIdx) && c.compare(get(leftIdx), pivot)<0) leftIdx++;
            while(Utilities.isValidIndex(this, rightIdx) && c.compare(get(rightIdx), pivot)>0) rightIdx--;
            if(leftIdx<=rightIdx){
                swap(leftIdx, rightIdx);
                leftIdx++;
                rightIdx--;
            }
        }
        if(lowIdx<rightIdx) quickSort(c, lowIdx, rightIdx);
        if(leftIdx<highIdx) quickSort(c, leftIdx, highIdx);

        return this;
    }

    public LinkedList<T> quickSort(int lowIdx, int highIdx){
        return quickSort(Comparable::compareTo, lowIdx, highIdx);
    }

    // performs a binary search on the list & returns the offset from the head or the expected offset from the head if not found
    // likely to fail if list has not been sorted prior to calling or if equals() has not been overridden
    public int binarySearch(Comparator<T> c, T item){
        int low=0, high=size-1, mid;
        if(size==0) return Integer.MIN_VALUE;
        // if it's sorted desc instead of asc, the default compare & the comparator will probably have opposite signs
        boolean desc = c.compare(get((high+low)/2), item)*get((high+low)/2).compareTo(item) < 0;

        if(desc){
            do{
                mid=(high+low)/2;
                if(get(mid).equals(item)) return mid;
                if(c.compare(get(mid), item)<0) low=mid+1;
                else high=mid-1;
            }while(low<=high);
        }

        do{
            mid=(high+low)/2;
            if(get(mid).equals(item)) return mid;
            if(c.compare(get(mid), item)>0) high=mid-1;
            else low=mid+1;
        }while(low<=high);

        mid = desc ? c.compare(get(mid), item)>0 ? (high+low-1)/2 : (high+low+1)/2 : mid;
        return mid*-1-1;
    }

    public int binarySearch(T item){
        return binarySearch(Comparable::compareTo, item);
    }
}
