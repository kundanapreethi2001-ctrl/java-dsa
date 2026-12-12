package LinkedLists;

public class LinkedListPrinter {

    public static void print(Node first){

        Node temp = first;

        while(temp!=null){
            System.out.print(temp.data + " -> ");
            temp=temp.next;
        }

        System.out.println("null");

    }

}
