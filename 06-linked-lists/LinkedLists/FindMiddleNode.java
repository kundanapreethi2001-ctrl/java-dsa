package LinkedLists;

public class FindMiddleNode {

    public static void main (String[] args){

        Node first = CreateLinkedList.createList();

        int count=0;
        Node temp = first;

        while(temp!=null){
            count++;
            temp=temp.next;
        }


        Node tem = first;
        for(int i=0;i<count/2;i++){
                tem=tem.next;
        }

        int middleNode = tem.data;
        System.out.println(middleNode);

    }

}
