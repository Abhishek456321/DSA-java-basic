public class StackImplementation{
    public static void main(String[] args) {
        Stack stack=new Stack();
        stack.push(5);
        stack.push(6);
       System.out.println(stack.pop());
       System.out.println(stack.pop());
       System.out.println(stack.pop());
       stack.show();
       System.out.println(stack.pop());
    }
}