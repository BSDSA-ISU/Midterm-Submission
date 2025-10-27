import java.util.*;

class NodeThing {
    int val;
    NodeThing left, right;
    NodeThing(int v) {
        val = v;
        left = right = null;
    }
}

public class NumberSix {
    NodeThing root;

    // a. make a complete binary tree using level order input
    public void buildTree(List<Integer> vals) {
        if (vals.isEmpty()) {
            System.out.println("no data no tree");
            return;
        }
        root = new NodeThing(vals.get(0));
        Queue<NodeThing> q = new LinkedList<>();
        q.add(root);
        int i = 1;
        while (i < vals.size()) {
            NodeThing cur = q.poll();
            if (i < vals.size()) {
                cur.left = new NodeThing(vals.get(i++));
                q.add(cur.left);
            }
            if (i < vals.size()) {
                cur.right = new NodeThing(vals.get(i++));
                q.add(cur.right);
            }
        }
    }

    // b. inorder
    public void inorder(NodeThing node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.val + " ");
        inorder(node.right);
    }

    // c. preorder
    public void preorder(NodeThing node) {
        if (node == null) return;
        System.out.print(node.val + " ");
        preorder(node.left);
        preorder(node.right);
    }

    // d. postorder
    public void postorder(NodeThing node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.val + " ");
    }

    // e. print leaf nodes
    public void leaves(NodeThing node) {
        if (node == null) return;
        if (node.left == null && node.right == null) {
            System.out.print(node.val + " ");
            return;
        }
        leaves(node.left);
        leaves(node.right);
    }

    // f. compute height
    public int height(NodeThing node) {
        if (node == null) return 0;
        int l = height(node.left);
        int r = height(node.right);
        return Math.max(l, r) + 1;
    }

    public static void main(String[] args) {
        NumberSix t = new NumberSix();

        List<Integer> data = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        t.buildTree(data);

        System.out.print("Inorder: ");
        t.inorder(t.root);
        System.out.println();

        System.out.print("Preorder: ");
        t.preorder(t.root);
        System.out.println();

        System.out.print("Postorder: ");
        t.postorder(t.root);
        System.out.println();

        System.out.print("Leaf nodes: ");
        t.leaves(t.root);
        System.out.println();

        System.out.println("Height: " + t.height(t.root));
    }
}
