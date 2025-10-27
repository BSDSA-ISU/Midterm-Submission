class Loopy {
    int thing;
    Loopy next;
    Loopy(int thing) {
        this.thing = thing;
        this.next = null;
    }
}

public class CircularQueue {
    private Loopy front;
    private Loopy back;

    public CircularQueue() {
        front = back = null;
    }

    public void enqueue(int x) {
        Loopy newguy = new Loopy(x);
        if (front == null) {
            front = back = newguy;
            back.next = front;
            return;
        }
        back.next = newguy;
        back = newguy;
        back.next = front;
    }

    public int dequeue() {
        if (front == null) {
            System.out.println("bro queue is empty");
            return -1;
        }
        int val = front.thing;
        if (front == back) {
            front = back = null;
        } else {
            front = front.next;
            back.next = front;
        }
        return val;
    }

    public void display() {
        if (front == null) {
            System.out.println("nothing here but despair");
            return;
        }
        Loopy tmp = front;
        do {
            System.out.print(tmp.thing + " ");
            tmp = tmp.next;
        } while (tmp != front);
        System.out.println();
    }

    public static void main(String[] args) {
        CircularQueue q = new CircularQueue();

        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.display();

        q.dequeue();
        q.display();

        q.enqueue(4);
        q.enqueue(5);
        q.display();

        q.dequeue();
        q.dequeue();
        q.dequeue();
        q.dequeue(); // chaos mode
        q.display();
    }
}
