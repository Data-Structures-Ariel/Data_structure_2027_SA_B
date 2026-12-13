package Week06;

import Structures.Node;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

public class MyQueue<E> implements Queue<E> {

    private int size;
    private Node<E> head;
    private Node<E> tail;

    //O(1)
    @Override
    public int size() {
        return size;
    }


    //O(1)
    @Override
    public boolean isEmpty() {
        return size == 0 || head == null;
    }


    //O(1)
    @Override
    public boolean add(E e) {
        Node<E> newNode = new Node<>(e);
        size++;
        if (head == null)
            head = tail = newNode;
        else {
            tail.setNext(newNode);
            tail = newNode;
        }
        return true;
    }


    //O(1)
    @Override
    public E remove() {
        if (isEmpty())
            throw new NoSuchElementException();
        return poll();
    }


    //O(1)
    @Override
    public E poll() {
        if (isEmpty())
          return null;
        size--;
        E item = head.getValue();
        head = head.getNext();
        if (head == null)
            tail = null;
        return item;
    }

    //O(1)
    @Override
    public E peek() {
        if (isEmpty())
            return null;
        E item = head.getValue();
        return item;
    }

    //--------------------------------------------------

    //O(1)
    @Override
    public E element() {
        if (isEmpty())
            throw new NoSuchElementException();
        return head.getValue();
    }
    @Override
    public boolean remove(Object o) {
        if (isEmpty())
            return false;

        return false;
    }

    @Override
    public boolean contains(Object o) {
        return false;
    }

    @Override
    public Iterator<E> iterator() {
        return null;
    }

    @Override
    public Object[] toArray() {
        return new Object[0];
    }

    @Override
    public <T> T[] toArray(T[] a) {
        return null;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        return false;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        return false;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        return false;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        return false;
    }

    @Override
    public void clear() {
        head = tail = null;
        size = 0;
    }

    @Override
    public boolean offer(E e) {
        return add(e);
    }

}
