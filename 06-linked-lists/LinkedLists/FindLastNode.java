package LinkedLists;

public class FindLastNode {

    public static void main (String[] args){

        Node first = CreateLinkedList.createList();

        Node temp = first;
        while(temp.next!=null){
            temp=temp.next;
        }

        int lastNode = temp.data;

        System.out.println(lastNode);

    }

}
