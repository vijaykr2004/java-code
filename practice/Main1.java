class Node{
		int data;
		Node next;
		Node(int data) {
		this.data=data;
		this.next=null;
		}
	}
	public class Main1{
		Node head;
		public void Search(int key) {
	    Node current =head;
	    int position =1;
	    int flag=0;
	    while(current !=null) {
	    if(current.data == key) {
	    System.out.println("element "+key+"found at position"+position);
	    flag++;	
	    }
	    current=current.next;
	    position++;
	    }
	    if(flag==0) {
	    System.out.print("element not found");
	    }
	    
		}
		public void End(int data) {
		Node n1=new Node(data);
		if(head == null) {
				head=n1;
				return;	
			}
		
		Node current =head;
		while(current.next!=null) {
		current=current.next;	
		}
		current.next=n1;
		return ;
		
		}
	public void Start(int data) {
		Node n2 =new Node(data);
		n2.next=head;
		head=n2;
		
		
		
	}
	public void Between(int position , int data) {
		Node n3=new Node(data);
		if(position==1) {
		n3.next=head;
		head=n3;
		return;
		}
		Node current =head;
		int count =1;
		while(current != null && count < position-1) {
			current=current.next;
			count++;
		
		}
		if(current == null) {
		System.out.println("position out of range");
		return;
		}
		n3.next=current.next;
		current.next=n3;
	}
		
	public void Display(){
		Node current=head;
		while(current!=null) {
		System.out.print(current.data + "-->");
		current=current.next;
		}
		System.out.println("Null");
		
	}
	public void DeleteStart() {
		if(head==null) {
			System.out.println("Can't Delete, List is Empty");
		}
		head= head.next;
	}
	public void DeleteEnd() {
	if(head==null) {
	System.out.println("Can't Delete, List is Empty");
	}
	Node current =head;
	while(current.next.next!= null) {
		current=current.next;
	}
	current.next=null;
		
	
	}
	public void DeleteBetween(int position) {
		if(head==null) {
			System.out.println("Can't Delete, List is Empty");
			return;
		}
		if(position==1) {
			head=head.next;
			return;
			
		}
		Node current=head;
		int count =1;
		while(current!=null && count <position-1) {
			current=current.next;
			count++;
		}
		if(current.next ==null || current==null) {
			System.out.println("Position Out of range");
			return;
		}
		current.next=current.next.next;
		
		
	}
	public void Revered(){
		Node prev =null;
		Node current =head;
		Node next=null;
		while(current!=null) {
		next=current.next;
		current.next=prev;
		prev=current;
		current=next;
		}
		head=prev;
	}
	public void middle(){
	if(head==null) {
	System.out.println(" List is Empty");
	return;
	}
	Node slow=head;
	Node fast =head;
	while(fast!=null && fast.next!=null) {
		slow=slow.next;
		fast=fast.next.next;

	}
	System.out.println("Middle Element: " + slow.data);
	}

	public static void main(String []args){
		Main1 list =new Main1();
		list.End(10);
		list.End(20);
		list.End(30);
		list.End(40);
		list.End(50 );

		list.Start(5);
		list.Start(1);
// 		list.Between(3, 3);
// 		list.Between(2, 3);
// 		list.Between(10, 3);
// 		list.Between(8, 59);
		
// 		list.Display();
// list.Search(3);
// 		list.DeleteEnd();
// 		list.DeleteStart();
// 		list.DeleteBetween(4);
// 		list.Revered();

		list.Display();
		list.middle();
		
		
	
	
	
	}
	}
	
