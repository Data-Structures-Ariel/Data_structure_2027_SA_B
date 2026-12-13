package Week06;

import Structures.Node;

import java.util.EmptyStackException;

public class MyStack<E> {

    private int size;
    private Node<E> head;


    public MyStack() {
        this.size = 0;
        this.head = null;
    }

    //O(1)
    public E push(E item) {
        Node<E> newNode = new Node<>(item);
        newNode.setNext(head);
        head = newNode;
        size++;
        return item;
    }

    // O(1)
    public E pop() {
        if (empty())
            throw new EmptyStackException();
        E obj;
        obj = peek();
        head = head.getNext();
        size--;
        return obj;
    }

    //O(1)
    public E peek() {
        if (empty())
            throw new EmptyStackException();

        E item = head.getValue();

        return item;
    }

    //O(1)
    public boolean empty() {
        return size == 0 || head == null;
    }

    //O(n)
    public int search(Object o) {
        Node<E> temp = head;
        int index = 0;
        while (temp != null) {
            index++;
            if (o == null ? temp.getValue() == null : o.equals(temp.getValue()))
                return index;
            temp = temp.getNext();
        }

        return -1;
    }
}
