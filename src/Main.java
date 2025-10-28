public class Main {
    public static void main(String[] args) {

        System.out.println("=== ARRAY STACK TEST ===");
        Stack s1 = new Stack();
        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.peek();
        s1.pop();
        s1.pop();
        s1.pop();
        s1.pop();

        System.out.println("\n=== LINKED STACK TEST ===");
        LinkedStack s2 = new LinkedStack();
        s2.push(5);
        s2.push(15);
        s2.push(25);
        s2.peek();
        s2.pop();
        s2.pop();
        s2.pop();
        s2.pop();

        System.out.println("\n=== CIRCULAR QUEUE TEST ===");
        CircularQueue q1 = new CircularQueue();
        q1.enqueue(5);
        q1.enqueue(12);
        q1.enqueue(9);
        q1.enqueue(1);
        q1.enqueue(7);
        q1.dequeue();
        q1.dequeue();
        q1.enqueue(5);

        System.out.println("\n=== LINKED QUEUE TEST ===");
        LinkedQueue q2 = new LinkedQueue();
        q2.enqueue(5);
        q2.enqueue(12);
        q2.enqueue(9);
        q2.enqueue(1);
        q2.enqueue(7);
        q2.dequeue();
        q2.dequeue();
        q2.enqueue(5);
        q2.display();
    }
}
