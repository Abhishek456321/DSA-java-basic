public class Stack {

    int [] stack= new int[6];
    int top=0;
    
    public void push(int data)
    {

        if(top<=stack.length-1)
        {
        stack[top]=data;
        top++;
        }
        else
        {
            System.out.println("Stack is Full.");
        }
         
    }

    public int pop()
    {
        int data=0;
        if (top>0){
        data=stack[top-1];
        stack[top-1]=0;
        top--;
       
     }
        else{
            System.out.println("Stack is empty.");
        }
        return data;
    }


    public void show()
    {
        for(int i:stack){
            System.out.print(i+" ");
        }
        System.out.println("");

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
