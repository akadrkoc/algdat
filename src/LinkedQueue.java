public class LinkedQueue {
    private QNode front = null;
    private QNode rear = null;

    public void enqueue(int a) {
        QNode t = new QNode(a);
        if (front == null) front = rear = t;
        else {
            rear.next = t;
            rear = t;
        }
        System.out.println(a + " ble lagt til i køen");
    }

    public void dequeue() {
        if (front == null) {
            System.out.println("Køen er tom");
            return;
        }
        System.out.println(front.data + " ble fjernet fra køen");
        front = front.next;
        if (front == null) rear = null;
    }

    public void display() {
        if (front == null) {
            System.out.println("Køen er tom");
            return;
        }
        System.out.print("Elementer i køen: ");
        QNode temp = front;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
