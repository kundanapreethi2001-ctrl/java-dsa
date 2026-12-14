package StacksAndQueues;

public class StackCreationArray {

    public static void main (String[] args){

        StackUsingArray st = new StackUsingArray(4);

        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println(st.peek());

        st.pop();

        System.out.println(st.peek());

        System.out.println(st.isEmpty());

        System.out.println(st.stackSize());



    }

}
