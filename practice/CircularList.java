public class CircularList {
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
Node head;
public void add(int data){
    Node newnode =new Node(data);
    if(head==null){
        head=newnode;
        newnode.next=head;

    }
    Node current =head;
    while(current.next!=head){
        current=current.next;
    }
    current.next=newnode;
    newnode.next=head;
}
void display(){
    if(head==null){
        System.out.println("List is empty");
        return;
    }
    Node current =head;
    while(current.next!=head){
        System.out.print(current.data+" ");
        current=current.next;
    }
    System.out.println(current.data+"->"+head.data); 

}
public static void main(String[] args) {
    CircularList c=new CircularList();
    c.add(1);
    c.add(2);
    c.add(3);
    c.add(4);
    c.add(5);
    c.display();
}

}
