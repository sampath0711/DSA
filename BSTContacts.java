class BSTContacts {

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

    boolean search(Node root, String key) {
        if (root == null)
            return false;

        if (key.equals(root.key))
            return true;

        if (key.compareTo(root.key) < 0)
            return search(root.left, key);
        else
            return search(root.right, key);
    }

    public static void main(String[] args) {
        BSTContacts tree = new BSTContacts();

        tree.root = tree.insert(tree.root, "Ravi");
        tree.insert(tree.root, "Anu");
        tree.insert(tree.root, "Sita");
        tree.insert(tree.root, "Kiran");
        tree.insert(tree.root, "Deepa");

        // Search example
        if (tree.search(tree.root, "Deepa"))
            System.out.println("Contact found");
        else
            System.out.println("Contact not found");
    }
}