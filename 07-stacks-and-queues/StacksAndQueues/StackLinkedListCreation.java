package StacksAndQueues;

import LinkedLists.Node;

public class StackLinkedListCreation {

    public static void main (String[] args){

        StackUsingLinkedList st = new StackUsingLinkedList();

        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println(st.peek());
        st.pop();
        System.out.println(st.peek());

        System.out.println(st.size());

    }

}
