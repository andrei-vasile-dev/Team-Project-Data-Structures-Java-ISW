package treeappe;

public class MyStackE {
    protected int maxSize;
    protected Object[] stackArray; //Object => pentru a putea pune valori null
    protected int top;
    
    public MyStackE(int s){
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
