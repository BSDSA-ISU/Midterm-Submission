public class StackUsingArray {
    private int limit;
    private int[] stuff;
    private int topThing;

    public StackUsingArray(int size) {
        limit = size;
        stuff = new int[size];
        topThing = -1;
    }

    public void push(int thing) {
        if (isFull()) {
            System.out.println("nah bro it's full");
            return;
        }
        stuff[++topThing] = thing;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("nothing left to pop man");
            return -1;
        }
        return stuff[topThing--];
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("bro it's empty");
            return -1;
        }
        return stuff[topThing];
    }

    public boolean isEmpty() {
        return topThing == -1;
    }

    public boolean isFull() {
        return topThing == limit - 1;
    }

    public void show() {
        if (isEmpty()) {
            System.out.println("there’s literally nothing here");
            return;
        }
        for (int i = 0; i <= topThing; i++) {
            System.out.print(stuff[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        StackUsingArray s = new StackUsingArray(4);

        s.push(11);
        s.push(22);
        s.push(33);
        s.show();

        System.out.println("peek: " + s.peek());
        s.pop();
        s.show();

        s.push(99);
        s.push(55);
        s.push(77);
        s.show();

        System.out.println("empty? " + s.isEmpty());
        System.out.println("full? " + s.isFull());
    }
}
