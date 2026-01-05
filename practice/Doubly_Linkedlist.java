public class Doubly_Linkedlist {
class Node{
    int data;
    Node prev;
    Node next;
    Node(int data){
        this.data=data;
        prev=null;
        next=null;
}

}
Node head;
public void insertStart(int data){
    Node n1=new Node(data);
    if(head==null){
        head=n1;
        return;
    }
    n1.next=head;
    head.prev=n1;
    head=n1;

}
public void display(){
    Node current =head;
    // System.out.print("null" +" <- ");

    while(current!=null){
        // System.out.print(current.data+"-> ");
        current=current.next;
    }
    // System.out.println("null");

}
public static void main(String[] args){
    Doubly_Linkedlist list=new Doubly_Linkedlist();
    list.insertStart(10);
    list.insertStart(20);
    list.insertStart(30);
    list.insertStart   (40);
    list.display();
}
}

