import java.util.EmptyStackException;
import java.util.LinkedList;
import java.util.Stack;

public class my<T> {
    private LinkedList<T> stack;
    public my() {
        stack = new LinkedList<>();
    }
    public void push(T element){
        stack.addFirst(element);
    }
    public T pop(){
        if(stack.isEmpty()){
            throw new EmptyStackException();
        }
        return stack.removeFirst();
    }
    public int size(){
        return stack.size();
    }
    public boolean isEmpty(){
        if(stack.size()==0){
            return true;
        }
        return false;
    }
     static void stackOf(){
        my<String> stack = new my<>();
        stack.push("Five");
        stack.push("Six");
        stack.push("Seven");
        stack.push("Eight");
        System.out.println(stack.size());

    }

}

