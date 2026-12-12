package LinkedLists;

public class CreateLinkedList {

    public static Node createList() {
        Node first = new Node(10);
        first.next = new Node(20);
        first.next.next = new Node(30);
        first.next.next.next = new Node(40);
        first.next.next.next.next = new Node(50);

        return first;
    }

    public static void main(String[] args){

        Node first = createList();
        LinkedListPrinter.print(first);


    }

}
