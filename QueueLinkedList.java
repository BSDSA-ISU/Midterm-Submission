class Nodey {
    int thing;
    Nodey next;
    Nodey(int thing) {
        this.thing = thing;
        this.next = null;
    }
}

public class QueueLinkedList {
    private Nodey front;
    private Nodey back;

    public QueueLinkedList() {
        front = back = null;
    }

    public void enqueue(int x) {
        Nodey newguy = new Nodey(x);
        if (back == null) {
            front = back = newguy;
            return;
        }
        back.next = newguy;
        back = newguy;
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("queue empty bruh");
            return -1;
        }
        int val = front.thing;
        front = front.next;
        if (front == null) back = null;
        return val;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("nothing to see chief");
            return -1;
        }
        return front.thing;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void show() {
        if (isEmpty()) {
            System.out.println("void line");
            return;
        }
        Nodey tmp = front;
        while (tmp != null) {
            System.out.print(tmp.thing + " ");
            tmp = tmp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        QueueLinkedList q = new QueueLinkedList();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.show();

        System.out.println("peek: " + q.peek());
        q.dequeue();
        q.show();

        q.dequeue();
        q.dequeue();
        q.dequeue(); // chaos test
    }
}
