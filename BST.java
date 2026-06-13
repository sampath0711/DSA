class BST {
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
 public static void main(String[] args) {
 BST tree = new BST();
 tree.root = tree.insert(tree.root, "mango");
 tree.insert(tree.root, "apple");
 tree.insert(tree.root, "zebra");
 tree.insert(tree.root, "data");
 tree.insert(tree.root, "cat");
 }
}