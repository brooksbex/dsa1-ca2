package dsa.dsa1_ca2.utils;

import java.util.Iterator;

public class CIterator<K> implements Iterator<K> {
    Node<K> pos; // current position

    CIterator(Node<K> node){pos=node;}

    @Override
    public boolean hasNext(){return pos!=null;}

    @Override
    public K next(){
        Node<K> tmp = pos;
        pos = pos.getNext();
        return tmp.getData();
    }

    public boolean hasPrev(){return pos.getPrev()!=null;}

    public K prev(){
        Node<K> tmp = pos;
        pos = pos.getPrev();
        return tmp.getData();
    }
}
