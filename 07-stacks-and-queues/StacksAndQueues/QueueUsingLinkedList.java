package StacksAndQueues;

import LinkedLists.Node;

public class QueueUsingLinkedList {

    Node front = null;
    Node rear = null;

    public void enqueue(int value){

        Node newNode = new Node(value);

        if(front == null){

            front = newNode;
            rear = newNode;

            return;

        }

        rear.next = newNode;
        rear = newNode;

    }

    public void dequeue(){

        if(front == null){

            return;

        }

        front = front.next;

        if(front == null){
            rear = null;
        }

    }

    public int peek(){

        if(front == null){
            return -1;
        }

        return front.data;

    }

    public boolean isEmpty(){

        if(front == null){
            return true;
        }

        return false;

    }


}
