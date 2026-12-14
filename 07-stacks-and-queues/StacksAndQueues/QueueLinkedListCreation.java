package StacksAndQueues;

public class QueueLinkedListCreation {

    public static void main (String[] args){

        QueueUsingLinkedList q = new QueueUsingLinkedList();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.peek());

        q.dequeue();

        System.out.println(q.peek());
        System.out.println(q.isEmpty());

        q.dequeue();
        q.dequeue();

        System.out.println(q.isEmpty());

    }

}
