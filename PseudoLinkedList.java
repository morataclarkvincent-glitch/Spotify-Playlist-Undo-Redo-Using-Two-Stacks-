/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pseudolinkedlist;

/**
 *
 * @author BED
 */
public class PseudoLinkedList {

    private String[] data;   // backing array
    private int size;        // number of elements

    public PseudoLinkedList(int capacity) {
        data = new String[capacity];
        size = 0;
    }

    // Add an element to the end
    public void add(String value) {
        if (size >= data.length) {
            System.out.println("List is full! Cannot add " + value);
            return;
        }
        data[size++] = value;
        System.out.println("Added: " + value);
    }

    // Peek first element (like queue)
    public String peek() {
        if (size == 0) {
            System.out.println("List is empty!");
            return null;
        }
        return data[0];
    }

    // Poll (remove first element like a queue)
    public String poll() {
        if (size == 0) {
            System.out.println("List is empty! Nothing to poll.");
            return null;
        }
        String first = data[0];
        // shift everything left
        for (int i = 1; i < size; i++) {
            data[i - 1] = data[i];
        }
        size--;
        data[size] = null; // cleanup
        return first;
    }

    // Pop (remove last element like a stack)
    public String pop() {
        if (size == 0) {
            System.out.println("List is empty! Nothing to pop.");
            return null;
        }
        String last = data[size - 1];
        data[--size] = null;
        return last;
    }

    // Display contents
    public void printList() {
        if (size == 0) {
            System.out.println("List is empty!");
            return;
        }
        System.out.print("List: ");
        for (int i = 0; i < size; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }

    // Main for demo
    public static void main(String[] args) {
        PseudoLinkedList list = new PseudoLinkedList(5);

        list.add("Song A");
        list.add("Song B");
        list.add("Song C");
        list.printList();

        System.out.println("Peek: " + list.peek()); // should be Song A
        System.out.println("Poll: " + list.poll()); // removes Song A
        list.printList();

        System.out.println("Pop: " + list.pop());   // removes Song C
        list.printList();
    }
}


