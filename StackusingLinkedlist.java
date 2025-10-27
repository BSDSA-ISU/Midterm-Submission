class Node {
    int thing;
    Node next;

    Node(int thing) {
        this.thing = thing;
        this.next = null;
    }
}

public class StackusingLinkedlist {
    private Node head;

    public StackusingLinkedlist() {
        head = null;
    }

    public void push(int value) {
        Node newGuy = new Node(value);
        newGuy.next = head;
        head = newGuy;
    }

    public int pop() {
        if (head == null) {
            System.out.println("bro... it's empty");
            return -1;
        }
        int temp = head.thing;
        head = head.next;
        return temp;
    }

    public int peek() {
        if (head == null) {
            System.out.println("nothing to see here");
            return -1;
        }
        return head.thing;
    }

    public void show() {
        if (head == null) {
            System.out.println("void. absolute void.");
            return;
        }
        Node cur = head;
        while (cur != null) {
            System.out.print(cur.thing + " ");
            cur = cur.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        StackusingLinkedlist s = new StackusingLinkedlist();

        s.push(10);
        s.push(20);
        s.push(30);
        s.show();

        System.out.println("peek: " + s.peek());
        s.pop();
        s.show();

        s.pop();
        s.pop();
        s.pop(); // let's break it
    }
}
