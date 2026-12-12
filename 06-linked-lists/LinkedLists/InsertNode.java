package LinkedLists;

public class InsertNode {

    static Node insertAtBeginning(Node first, int value){

        Node newNode = new Node(value);
        newNode.next=first;
        return newNode;

    }

    static Node insertNodeAtEnd(Node first, int value){

        Node temp = first;
        while(temp.next!=null){
            temp=temp.next;
        }

        Node newNode = new Node(value);
        temp.next=newNode;

        return first;

    }

    static Node insertAtPosition(Node first, int value, int position){

        int count = 0;
        Node temp = first;
        Node newNode = new Node(value);
        while(temp!=null){
            if(count==position){
                break;
            }

            count++;
            temp=temp.next;
        }

        newNode.next=temp.next;
        temp.next=newNode;

        return first;


    }

    public static void main(String[] args){

        Node first = CreateLinkedList.createList();

        first = insertAtPosition(first,35,2);
        first = insertAtBeginning(first,0);
        first = insertNodeAtEnd(first,60);

        LinkedListPrinter.print(first);

    }

}
