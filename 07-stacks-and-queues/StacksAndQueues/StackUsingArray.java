package StacksAndQueues;

public class StackUsingArray {

        int[] stack;
        int top = -1;
        int len;

        public StackUsingArray(int size) {
            stack = new int[size];
            len = size;
        }


        public void push(int num){

            if(top == len-1){
                System.out.println("Stack Overflow");
                return;
            }

            top++;
            stack[top] = num;

        }

        public void pop(){

            if(top == -1){
                System.out.println("Stack Underflow");
                return;
            }

            top--;

        }

        public int peek(){

            if(top == -1){
                return -1;
            }

            return stack[top];

        }

        public boolean isEmpty(){

            if(top==-1){
                return true;
            }

            return false;

        }

        public int stackSize(){

            return top + 1;

        }

        public boolean isFull(){

            if(top == stack.length-1){
                return true;
            }

            return false;

        }

}




