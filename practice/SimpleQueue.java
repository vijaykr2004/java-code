public class SimpleQueue {
    int size=5;
    int Queue[] = new int[size];
    int rear=-1;
    int front=-1;
    boolean isFull() {
        return rear == size - 1;
    }
    boolean isEmpty() {
        return front == rear;
    }
    void enqueue(int value) {
        if (isFull()) {
            System.out.println("Stack is full");
        } else {
            rear++;
            Queue[rear] = value;
            System.out.println("enqueued: " + value);
        }
    }
    int dequeue() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        } else {
            front++;
            int value = Queue[front];
            System.out.println("Dequeued: " + value);
            return value;
        }
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.print("Stack elements: ");
            for (int i = front + 1; i <= rear; i++) {
                System.out.print(Queue[i] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        SimpleQueue stack = new SimpleQueue();
        stack.enqueue(10);
        stack.enqueue(20);
        stack.enqueue(30);
        stack.display();
        stack.dequeue();
        stack.display();
    }
}