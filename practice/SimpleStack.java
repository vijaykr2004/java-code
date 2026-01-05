public class SimpleStack {
    int size;
    int Stack[];
    int top;
    public SimpleStack(int size) {
        this.size = size;
        Stack = new int[size];
        top = -1;
    }
    boolean isFull() {
        return top == size - 1;
    }
    boolean isEmpty() {
        return top == -1;
    }
    void push(int value) {
        if (isFull()) {
            System.out.println("Stack is full");
        } else {
            top++;
            Stack[top] = value;
            System.out.println("Pushed: " + value);
        }
    }
    int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        } else {
            int value = Stack[top];
            top--;
            System.out.println("Popped: " + value);
            return value;
        }
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.print("Stack elements: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(Stack[i] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        SimpleStack stack = new SimpleStack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();
        stack.pop();
        stack.display();
    }
}