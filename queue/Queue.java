public class Queue {

    int[] queue=new int[6];
    int size;
    int front;
    int rear;
    public void enQueue(int data){
        if(!isFull()){
           queue[rear]=data;
       rear = (rear+1)%6;
       size++;
        }
       
    }
    public int deQueue(){

        if(!isEmpty())
        {
          int data=queue[front];
          front=(front+1)%6;
          size--;
          return data;
       }
       return -1;
        }
       
    public void show(){
        
        for(int i=0;i<size;i++){
            System.out.print(queue[(front+i)%6]+" ");
        }
    }
    public int getSize(){
        return size;
    }
    public boolean isEmpty(){
        return size==0;
    }
    public boolean isFull(){
        return size==6;
    }
    public void view(){

        for(int i:queue){
            System.out.print(i+" ");
        }
    }
}
