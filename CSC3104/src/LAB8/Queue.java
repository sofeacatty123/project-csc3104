package LAB8;

public class Queue{
    int SIZE = 5;
    int items[] = new int[SIZE];
    int front, rear;

    Queue() {
        front = -1;
        rear = -1;
    }

    // Check if the queue is full
    boolean isFull() {
        return (front == 0 && rear == SIZE - 1);
    }

    // Check if the queue is empty
    boolean isEmpty() {
        return (front == -1);
    }

    // Insert elements to the queue
    void enQueue(int element) {
        if (isFull()) {
            System.out.println("Queue is full");
        } else {
            if (front == -1) {
                front = 0; // Mark front as the first element
            }
            rear++;
            items[rear] = element; // Insert element at the rear
            System.out.println("Insert " + element);
        }
    }

    // Delete element from the queue
    int deQueue() {
        int element;
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        } else {
            element = items[front];
            if (front >= rear) {
                front = -1; // Reset the queue when only one element is left
                rear = -1;
            } else {
                front++; // Remove element from the front
            }
            return element;
        }
    }
}
