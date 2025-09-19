public class LinearLL{
    public static void main(String[] args) {
        LinearLinkList list=new LinearLinkList();
        list.insert(4);
        list.insert(3);
        list.insert(3);
        list.insert(2);
        list.insertAtStart(0);
        list.insertAtStart(1);
        list.insertAt(3,1000);
        list.insertAt(4,500);
        list.insertAt(0,500);
        list.deleteAt(0);
        list.deleteAt(5);
        list.deleteAt(3);
        list.show();
    }
}