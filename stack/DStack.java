public class DStack {
    int capacity=2;
      int [] stack= new int[capacity];
    int top=0;
    
    public void push(int data)
    {
        if(size()==capacity){
            expand();
        }
        stack[top]=data;
        top++;
      
    }

    private void expand() {
       int[] newStack=new int[capacity*2];
       capacity*=2;
       System.arraycopy(stack,0, newStack,0,size());
       stack=newStack; 
    }

    public int pop()
    {
        int data=0;
        if (top>0){
        data=stack[top-1];
        stack[top-1]=0;
        top--;
        shrink();
       
    }
        else
        {
            System.out.println("Stack is empty.");
        }
        return data;
    }


    private void shrink() {
     int length=size();
     if(length<=(capacity/2)/2)
    {
        capacity=capacity/2;
    } 
     int [] newStack=new int[capacity];
     System.arraycopy(stack,0, newStack,0, length);
     stack=newStack;
    }

    public void show()
    {
        for(int i:stack){
            System.out.print(i+" ");
        }
        System.out.println("");

    }
    public int size(){
        return top;
    }


    public int peek()
    {
        return stack[top-1];
    }


    public boolean isEmpty()
    {
       return top<=0; 
    }

}
