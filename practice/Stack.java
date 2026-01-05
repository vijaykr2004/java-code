class Stack{
    int max=5;
    int [] Stack=new int[max];
    int top =-1;
    void push(int data){
        if(top==max-1){
            System.out.println("Stack Overflow");
        }
        else{
            top++;
            Stack[top]=data;
            System.out.println(data+" pushed to stack");
        }
    }
    void pop(){
        if(top==-1){
            System.out.println("Stack Underflow");
        }
        else{
            // int popped=Stack[top];
            System.out.println();
            System.out.println(Stack[top]+" popped from stack");
            top--;

        }
    }
    void display(){
        if(top==-1){
            System.out.println("Stack is empty");
        }
        else{
            System.out.print("Stack elements are:");
            for(int i=0;i<=top;i++){
                System.out.print(Stack[i] + " ");
            }
            System.out.println();
        }
    }
    void displayone(){
        if(top==-1){
            System.out.println("Stack is empty");
        }
        else{
            System.out.print("Stack elements are:");
            for(int i=top;i>=0;i--){
                System.out.print(Stack[i] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Stack s=new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        s.display();
        s.displayone();

        s.pop();
        s.displayone();
        s.display();

    }
}