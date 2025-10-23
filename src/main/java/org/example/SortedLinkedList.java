package org.example;

import java.util.Iterator;

/**
 * Sorted linked list of elements holding either String or Integer values
 * providing basic functionalities add/remove an element, find index of a particular element,
 * iterate over the elements, print all the elements, return size of a list.
 * Natural elements ordering is used.
 * @param <T> T can be either String or Integer
 */
public class SortedLinkedList<T extends Comparable<T>> implements Iterable<T>{

    private SortedLinkedList() {}

    private Node<T> head;

    private int size = 0;

    private class Node<T> {
        private final T val;
        private Node<T> next;

        private Node (T t) {
            val = t;
        }
    }

    /**
     * Adds a new value into sorted linked list.
     * @param t   the value to be added. It cannot be null.
     * @return true in case of successful addition
     *            otherwise returns false
     */
    public boolean add(T t) {
        if (t == null) return false;
        Node<T> node = new Node<>(t);
        Node<T> next = head;
        if (next == null || next.val.compareTo(node.val) >= 0) {
            node.next = next;
            head = node;
        } else {
            while (next.next != null &&
                   next.next.val.compareTo(node.val) < 0) {
                next = next.next;
            }
            node.next = next.next;
            next.next = node;
        }
        size++;
        return true;
    }

    /**
     * Removes a value from sorted linked list.
     * @param t   the value to be removed.
     * @return removed object in case of successful removal
     *            otherwise returns null
     */
    public T remove(T t) {
        if (t == null || head == null) return null;
        Node<T> next = head;
        if (t.equals(head.val)) {
            T r = head.val;
            head = head.next;
            size--;
            return r;
        }
        while (next.next != null) {
            if (next.next.val.equals(t)) {
                T r = next.next.val;
                next.next = next.next.next;
                size--;
                return r;
            }
            next = next.next;
        }

        return null;
    }

    /**
     * Searches an element in the sorted linked list
     * t  element
     * @return index of the element in the sorted linked list if element is present
     *         -1 if element is not present
     */
    public int indexOf(T t) {
        if (t == null) return -1;
        int i = 0;
        Node<T> next = head;
        while (next != null) {
            if (t.equals(next.val)) return i;
            next = next.next;
            i++;
        }
        return -1;
    }

    public int size() {
        return this.size;
    }

    /**
     * @return iterator to iterate over node values
     */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            Node<T> current = head;
            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                T val = current.val;
                current = current.next;
                return val;
            }
        };
    }

    /**
     * prints all values of the sorted linked list in the preserved order
     */
    public void print() {
        Iterator<T> iterator = this.iterator();
        while (iterator.hasNext()) System.out.print(iterator.next() + " ");
        System.out.println();
    }

    /**
     * Creates sorted linked list holding int values (Integer objects)
     */
    public static SortedLinkedList<Integer> createIntSortedLinkedList() {
        return new SortedLinkedList<>();
    }

    /**
     * Creates sorted linked list holding string values (String objects)
     */
    public static SortedLinkedList<String> createStringSortedLinkedList() {
        return new SortedLinkedList<>();
    }
}