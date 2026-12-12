package LinkedLists;

public class CountNodes {

    public static void main(String[] args){

        Node first = CreateLinkedList.createList();

        int count = 0;
        Node temp = first;

        while(temp!=null){
            count++;
            temp=temp.next;
        }

        System.out.println("Total nodes: " + count);

    }

}
