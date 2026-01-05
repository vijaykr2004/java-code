 public class Linkedlist {
    class node {
        int data;
        node next;
        node(int data){
            this.data=data;
            this.next=null;
        }
    }
         node head;
    public void insertAtEnd(int data){
            node newNode=new node(data);
            if(head==null){
                head=newNode;
                return;
            }
            node current=head;
            while(current.next!=null){
                current=current.next;
            }
            current.next=newNode;
        }
        public void display(){
            node current=head;
            while(current!=null){
                System.out.print(current.data+" -> ");
                current=current.next;
            }
            System.out.println("null");
        }
    public static void main(String[] args) {
        Linkedlist list=new Linkedlist();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.display();

    }
}


    

