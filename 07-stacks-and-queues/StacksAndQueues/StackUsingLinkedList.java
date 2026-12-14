package StacksAndQueues;

import LinkedLists.Node;

public class StackUsingLinkedList {

    Node top = null;

    public void push(int value){

        Node newNode = new Node(value);

        newNode.next = top;
        top = newNode;

    }

    public void pop(){

        if(top == null){
            System.out.println("Stack Underflow");
            return;
        }

        top = top.next;

    }

    public int peek(){

        if(top == null){
            System.out.println("Stack Underflow");
            return -1;
        }

        return top.data;

    }

    public boolean isEmpty(){

        if(top == null){
            return true;
        }

        return false;

    }

    public int size(){

        int count = 0;
        Node temp = top;

        while(temp!=null){
            count++;
            temp = temp.next;
        }

        return count;

    }

}
