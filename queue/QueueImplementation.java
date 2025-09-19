public class QueueImplementation{
public static void main(String[] args) {
    Queue q=new Queue();
 q.enQueue(1);
 q.enQueue(2);
 q.enQueue(3);
 q.enQueue(4);
 q.enQueue(5);
 q.enQueue(6);
//  q.enQueue(4);
//  q.deQueue();
//  q.deQueue();
//  q.deQueue();
 q.deQueue();
 q.deQueue();
 q.deQueue();
 q.deQueue();
// System.out.println(q.getSize());
// System.out.println(q.isEmpty());
// System.out.println(q.isFull());
// System.out.println(q.isEmpty());
q.enQueue(100);
q.enQueue(200);
q.enQueue(300);
q.enQueue(400);
// q.show();
q.view();
}
}
