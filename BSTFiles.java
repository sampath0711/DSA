class BSTFiles {

    static class Node {
        String key;
        Node left, right;

        Node(String item) {
            key = item;
            left = right = null;
        }
    }

    Node root;

    Node insert(Node root, String key) {
        if (root == null)
            return new Node(key);

        if (key.compareTo(root.key) < 0)
            root.left = insert(root.left, key);
        else if (key.compareTo(root.key) > 0)
            root.right = insert(root.right, key);

        return root;
    }

    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.key + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {
        BSTFiles tree = new BSTFiles();

        tree.root = tree.insert(tree.root, "report");
        tree.insert(tree.root, "data");
        tree.insert(tree.root, "image");
        tree.insert(tree.root, "code");
        tree.insert(tree.root, "notes");

        tree.inorder(tree.root);
    }
}