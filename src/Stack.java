public class Stack {
    private final int N = 10;
    private int[] stack = new int[N];
    private int top = -1;

    public void push(int a) {
        if (top == N - 1) {
            System.out.println("Det er ikke mer plass i stakken.");
        } else {
            stack[++top] = a;
            System.out.println(a + " ble lagt til stakken.");
        }
    }

    public int pop() {
        if (top < 0) {
            System.out.println("Stakken er tom.");
            return -1;
        } else {
            int a = stack[top--];
            System.out.println(a + " ble fjernet fra stakken.");
            return a;
        }
    }

    public int peek() {
        if (top < 0) {
            System.out.println("Stakken er tom.");
            return -1;
        } else {
            System.out.println(stack[top] + " er på toppen av stakken.");
            return stack[top];
        }
    }
}
