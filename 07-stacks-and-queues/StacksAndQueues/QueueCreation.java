package StacksAndQueues;

public class QueueCreation {

    public static void main (String[] args){

        QueueUsingArray q  = new QueueUsingArray();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.peek());
        q.dequeue();
        System.out.println(q.peek());
        System.out.println(q.isEmpty());

    }

}
