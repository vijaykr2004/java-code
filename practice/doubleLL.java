public class doubleLL {
    class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    Node head;
    void insertAtBegging(int data){
        Node newNode = new Node(data);
        if(head!=null){
            newNode.next = head;
            head.prev = newNode;
        }
        head = newNode;
    }
     void display(){
        Node curr = head;
        while(curr!=null){
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
        System.out.println();
        
    }
    public static void main(String[] args) {
        doubleLL dll = new doubleLL();
        dll.insertAtBegging(10);
        dll.insertAtBegging(20);
        dll.insertAtBegging(30);    
        dll.display();        

    }
}
