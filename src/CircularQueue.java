public class CircularQueue {
    private final int N = 6;
    private int[] queue = new int[N];
    private int front = 0, rear = 0, count = 0;

    public void enqueue(int a) {
        if (count == N) {
            System.out.println("Det er ikke mer plass i køen.");
            return;
        }
        queue[rear] = a;
        rear = (rear + 1) % N;
        count++;
        System.out.println(a + " ble lagt til i køen.");
    }

    public void dequeue() {
        if (count == 0) {
            System.out.println("Køen er tom.");
            return;
        }
        int a = queue[front];
        front = (front + 1) % N;
        count--;
        System.out.println(a + " ble fjernet fra køen.");
    }
}
