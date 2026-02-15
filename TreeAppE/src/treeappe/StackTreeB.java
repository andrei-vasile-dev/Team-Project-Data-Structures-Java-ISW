/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treeappe;

/**
 *
 * @author Bianca
 */
public class StackTreeB {
     protected int maxSize;
    protected Object[] stackArray;
    protected int top;
    
    public StackTreeB(int s){
        maxSize = s;
        stackArray = new Object[maxSize];
        top = -1;
    }
    
    public void push(Object j){
        stackArray[++top] = j;
    }
    
    public Object pop(){
        return stackArray[top--];
    }
    
    public boolean isEmpty(){
        return (top == -1);
    }

}
