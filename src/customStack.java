import java.util.*;
public class customStack {
    protected int[] data;
    private static final int DEFAULT_SIZE=10;

    int ptr = -1;

    customStack(){
        this(DEFAULT_SIZE);
    }
    customStack(int size){
        this.data=new int[size];
    }
    public int pop() throws Exception{
        if(isEmpty()){
            throw new Exception("Cannot pop from an Empty Stack ");
        }
        int removed = data[ptr];
        ptr--;
        return removed;
    }

    public int peek() throws Exception{
        if(isEmpty()){
            throw new Exception("Cannot peek in an empty Stack ");
        }
        return data[ptr];
    }
    public boolean push(int item){
        if(isFull()){
            System.out.println("Stack is full");
            return false;
        }

        ptr++;
        data[ptr]=item;
        return true;
    }
    public boolean isFull(){
        return ptr == data.length-1;
    }
    public boolean isEmpty(){
        return ptr == -1;
    }
}
