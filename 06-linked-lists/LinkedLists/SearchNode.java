package LinkedLists;

public class SearchNode {

    static boolean Search(Node first, int target){

        Node temp = first;

        while(temp!=null){
            if(temp.data==target){
                return true;
            }

            temp = temp.next;
        }

        return false;

    }

    public static void main(String[] args){

        Node first = CreateLinkedList.createList();
        boolean result = Search(first,70);

        System.out.println(result);

    }

}
