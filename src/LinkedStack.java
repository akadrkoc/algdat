public class LinkedStack {
    private LNode top = null;

    public void push(int a) {
        LNode t = new LNode(a);
        t.next = top;
        top = t;
        System.out.println(a + " ble lagt til stakken");
    }

    public int pop() {
        if (top == null) {
            System.out.println("Stakken er tom");
            return -1;
        }
        int a = top.data;
        top = top.next;
        System.out.println(a + " ble fjernet fra stakken");
        return a;
    }

    public int peek() {
        if (top == null) {
            System.out.println("Stakken er tom");
            return -1;
        }
        System.out.println(top.data + " er på toppen av stakken");
        return top.data;
    }
}
