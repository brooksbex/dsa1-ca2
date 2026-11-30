package dsa.dsa1_ca2.utils;

public class Node<E> {
    private Node<E> next;
    private Node<E> prev;
    private E data;

    Node(E data){setData(data);}

    public Node<E> getNext() {
        return next;
    }

    public void setNext(Node<E> next) {
        this.next = next;
    }

    public Node<E> getPrev() {
        return prev;
    }

    public void setPrev(Node<E> prev) {
        this.prev = prev;
    }

    public E getData() {
        return data;
    }

    public void setData(E data) {
        this.data = data;
    }
}
