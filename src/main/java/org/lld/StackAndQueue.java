package org.lld;


import java.util.Scanner;

class Stack{
    private int []arr;
    private int size;
    private int top;
    public Stack(int size){
        this.size=size;
        this.arr=new int[size];
        this.top=-1;
    }
    public void peek(){
        if(top !=-1)
            System.out.println(arr[top]);
        else
            System.out.println("Stack underflow");
    }
    public void push(int val){
        if(top == size) {
            System.out.println("Stack OverFlow");
            return;
        }
        arr[++top]=val;
        System.out.println(val+" pushed successfully");
    }
    public void pop(){
        if(top == -1){
            System.out.println("Stack Underflow");
            return;
        }
        System.out.println(arr[top--]);
    }
    public boolean isEmpty() {
        return top == -1;
    }

    public void printStack() {
        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

}
class Queue{
    private int arr[];
    private int size;
    private int peek;
    public Queue(int size){
        this.size=size;
        arr=new int[size];
    }
}
public class StackAndQueue {
    
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        Stack st = new Stack(10);
        boolean isContinue= true;
        while(isContinue) {
            System.out.println("If you want to insert in stack press 1:");
            System.out.println("If you want to pop from stack press 2:");
            System.out.println("If you want to print the stack press 3:");
            System.out.println("Enter Your choice : ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.println("Enter the numer you want to add in stack : ");
                    int val = sc.nextInt();
                    st.push(val);
                }
                case 2 -> st.pop();

                case 3 -> st.peek();
                default -> isContinue = false;
            }
            System.out.println();
        }
    }

}
