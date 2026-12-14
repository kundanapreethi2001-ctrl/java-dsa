package StacksAndQueues;

public class QueueUsingArray {

    int[] queue = new int[5];
    int front = 0;
    int rear = -1;

    public void enqueue (int value){

        if(rear == queue.length-1){
            System.out.println("Queue is full");
            return;
        }

        rear++;
        queue[rear] = value;

    }

    public void dequeue (){

        if(rear == -1){
            System.out.println("Empty Queue");
            return;
        }

        front++;

    }

    public int peek(){

        if(rear == -1){
            return -1;
        }

        return queue[front];

    }

    public boolean isEmpty(){

        if(rear == -1){
            return true;
        }

        return false;

    }

}
