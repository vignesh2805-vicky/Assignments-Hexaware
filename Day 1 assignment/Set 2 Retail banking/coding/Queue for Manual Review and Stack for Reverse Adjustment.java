
class MyQueue {

    int[] queue = new int[5];
    int front = 0;
    int rear = -1;

    void enqueue(int transactionId) {

        if (rear == queue.length - 1) {
            System.out.println("Queue is full");
            return;
        }

        queue[++rear] = transactionId;

        System.out.println(
            "Added to review queue: T" + transactionId);
    }

    void dequeue() {

        if (front > rear) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println(
            "Reviewing transaction: T" + queue[front]);

        front++;
    }
}

class MyStack {

    int[] stack = new int[5];
    int top = -1;

    void push(int transactionId) {

        if (top == stack.length - 1) {
            System.out.println("Stack is full");
            return;
        }

        stack[++top] = transactionId;

        System.out.println(
            "Adjustment added: T" + transactionId);
    }

    void pop() {

        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println(
            "Reversing last adjustment: T" + stack[top]);

        top--;
    }
}

public class BankingReview {

    public static void main(String[] args) {

        System.out.println("QUEUE - MANUAL REVIEW");

        MyQueue q = new MyQueue();

        q.enqueue(101);
        q.enqueue(102);
        q.enqueue(103);

        q.dequeue();

        System.out.println();

        System.out.println("STACK - REVERSE ADJUSTMENT");

        MyStack s = new MyStack();

        s.push(101);
        s.push(102);
        s.push(103);

        s.pop();
    }
}

