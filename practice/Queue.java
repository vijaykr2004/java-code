class Queue {
    int size;
    int front;
    int rear;
    int Queue[];
    public Queue(int size) {
        this.size = size;
        Queue = new int[size];
        front = -1;
        rear = -1;
    }
    boolean isFull() {
        return rear == size - 1;
    }
    boolean isEmpty() {
        return front == rear;
    }
    void enqueue(int value) {
        if (isFull()) {
            System.out.println("Queue is full");
        } else {
            rear++;
            Queue[rear] = value;
            System.out.println("Enqueued: " + value);
        }
    }
    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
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
            System.out.println("Queue is empty");
        } else {
            System.out.print("Queue elements: ");
            for (int i = front + 1; i <= rear; i++) {
                System.out.print(Queue[i] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.display();
        q.dequeue();
        q.display();
    }
}