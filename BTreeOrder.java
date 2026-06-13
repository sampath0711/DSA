class BTreeOrder {
int m;
int n;
int keys[];
Node children[];
boolean leaf;

Node(int m,boolean leaf){
this.m = m;
this.leaf = leaf;
this.keys = new int[m - 1];
this.children = new Node[m];
this.n = 0;
}
void traverse() {
 int i;
 for (i = 0; i < n; i++) {
 if (!leaf)
 children[i].traverse();
 System.out.print(keys[i] + " ");
 }
 if (!leaf)
 children[i].traverse();
 }
 Node search(int k) {
 int i = 0;
 while (i < n && k > keys[i])
 i++;
 if (i < n && keys[i] == k)
 return this;
 if (leaf)
 return null;
 return children[i].search(k);
 }
void insertNonFull(int k) {
 int i = n - 1;
 if (leaf) {
 while (i >= 0 && keys[i] > k) {
 keys[i + 1] = keys[i];
 i--;
 }
 keys[i + 1] = k;
 n++;
 } else {
 while (i >= 0 && keys[i] > k)
 i--;
 if (children[i + 1].n == m - 1) {
 splitChild(i + 1, children[i + 1]);
 if (keys[i + 1] < k)
 i++;
 }
 children[i + 1].insertNonFull(k);
 }
 }
void splitChild(int i, Node y) {
 int mid = (m - 1) / 2; 
 Node z = new Node(m, y.leaf);
 z.n = (m - 1) - mid - 1;
 for (int j = 0; j < z.n; j++)
 z.keys[j] = y.keys[j + mid + 1];
  if (!y.leaf) {
 for (int j = 0; j <= z.n; j++)
 z.children[j] = y.children[j + mid + 1];
 }
 y.n = mid; 
 for (int j = n; j >= i + 1; j--)
 children[j + 1] = children[j];
 children[i + 1] = z;
 for (int j = n - 1; j >= i; j--)
keys[j + 1] = keys[j];
 // Move median up
 keys[i] = y.keys[mid];
 n++;
 }
 }
 Node root;
 int m;
 BTreeOrder(int m) {
 this.m = m;
 root = null;
 }
 void traverse() {
 if (root != null)
 root.traverse();
 }
 Node search(int k) {
 return (root == null) ? null : root.search(k);
 }
 void insert(int k) {
 if (root == null) {
 root = new Node(m, true);
 root.keys[0] = k;
 root.n = 1;
 } else {
 if (root.n == m - 1) {
 Node s = new Node(m, false);
 s.children[0] = root;
 s.splitChild(0, root);
 int i = 0;
 if (s.keys[0] < k)
 i++;
 s.children[i].insertNonFull(k);
 root = s;
 } else {
 root.insertNonFull(k);
 }
 }
 }
public static void main(String[] args) {
 BTreeOrder tree = new BTreeOrder(4);
 tree.insert(10);
 tree.insert(20);
 tree.insert(5);
 tree.insert(6);
 tree.insert(12);
 tree.insert(30);
 tree.insert(7);
 tree.insert(17);
 System.out.println("Traversal:");
 tree.traverse();
 }
}