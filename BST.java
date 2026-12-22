import java.util.ArrayList;

class BST {

    private Node root;
    private ArrayList<ArrayList<Integer>> out = new ArrayList<>();
    private int height = 0;
    private int max = 0;

    public BST()
    {
         root = null;
    }

    public BST(int key) {
        root = new Node(key);
    }

   
    //precondition: key must not already be in the tree
    //postcondition: adds the key value into the correct spot in the tree
    void insert(int key){
        insertHelper(key, root);

        insertHelperThree(key, root);

        // if (Math.abs(balance(root)) > 1){
        //     if (balance(root) > 1){
        //         Node aft = insertHelperTwo(key, root);
        //         System.out.println("aft: " + aft.key);
        //         Node mid = insertHelperTwo(aft.key, root);
        //         System.out.println("mid: " + mid.key);
        //         Node prev = null;
        //         if (!mid.equals(root)) prev = insertHelperTwo(mid.key, root);
        //         if (mid.left != null && mid.left.equals(aft)){
        //             if (aft.left != null && aft.left.key == key) rotateRight(mid, prev);
        //             else {
        //                 rotateLeft(aft, mid);
        //                 rotateRight(mid, prev);
        //             }
        //         }
        //         else{
        //             if (aft.right != null && aft.right.key == key) rotateLeft(mid, prev);
        //             else {
        //                 rotateRight(aft, mid);
        //                 rotateLeft(mid, prev);
        //             }
        //         }
        //     }
        // }
    }

    private void insertHelperThree(int key, Node r){
        if (r.key > key) insertHelperThree(key, r.left);    
        else if (r.key < key) insertHelperThree(key, r.right);
        if (Math.abs(balance(r)) > 1){
            if (balance(r) > 1){
                Node p = null;
                if (!r.equals(root)) p = removeHelper(r.key, root);
                if (r.right.right == null){
                    rotateRight(r.right, r);
                    rotateLeft(r, p);

                }
                else{
                    rotateLeft(r, p);
                }
            }
            else{
                System.out.println("pre prev: " + r.key);
                Node p = null;
                if (!r.equals(root)) p = removeHelper(r.key, root);
                if (r.left.left == null){
                    rotateLeft(r.left, r);
                    rotateRight(r, p);
                }
                else {
                    rotateRight(r, p);
                }
            }
        }
    }

    public static Node insertHelperTwo(int key, Node node){
        if ((node.left != null && node.left.key == key) || (node.right != null && node.right.key == key)) return node;
        if (node.key > key) return insertHelperTwo(key, node.left);
        else return insertHelperTwo(key, node.right);
    }

    //precondition: key is not a duplicate
    //postcondition: helps insert methods by adding the key value into the correct spot in the tree
    private void insertHelper(int key, Node r) {
        if (r.key > key){ 
            if (r.left == null) r.left = new Node(key);
            else insertHelper(key, r.left);
        }
        else if (r.key < key) {
            if (r.right == null) r.right = new Node(key);
            else insertHelper(key, r.right);
        }
    }

    //precondition: key must be defined
    //postcondition: returns true if the key is found in the tree, false otherwise
    boolean search(int key){

        return searchHelper(key, root);        

    }
    //precondition: key and r must be defined
    //postcondition: helps search method by returning true if the key is found in the tree, false otherwise
    private boolean searchHelper(int key, Node r) {
        
        boolean ans = false;

        if (r.key == key) ans = true;
        else if (r.key > key){ 
            if (r.left == null) ans = false;
            else ans = searchHelper(key, r.left);
        }
        else if (r.key < key) {
            if (r.right == null) return false;
            else ans = searchHelper(key, r.right);
        }

        return ans;
    }

    //precondition: key must be defined and there must not be a duplicate of it in the tree
    //postcondition: removes the key if it is in the tree
    void remove(int key){

        Node rPrev = removeHelper(key, root);

        if (search(key)){
            if (root.key == key){
                if (root.left == null) root = root.right;
                else {
                    if (root.left.right == null){
                        root.left.right = root.right;
                        root = root.left;
                    }
                    else{
                        Node n = removeDoubleTreeHelper(root.left);
                        Node nDaOne = new Node(n.right.key);
                        n.right = n.right.left;
                        nDaOne.left = root.left;
                        nDaOne.right = root.right;
                        root = nDaOne;
                    }
                }
            }
            else {
                Node n = removeHelper(key, root);
                if (n.left != null && n.left.key == key){
                    Node del = n.left;
                    if (del.left == null && del.right == null){
                        n.left = null;
                    }
                    else if ((del.left != null && del.right == null) || (del.right != null && del.left == null)){
                        if (del.right == null){
                            n.left = del.left;
                        }
                        else{
                            n.left = del.right;
                        }
                    }
                    else{
                        if (del.left.right == null){
                            del.left.right = del.right;
                            n.left = del.left;
                        }
                        else{
                            Node aN = removeDoubleTreeHelper(del.left);
                            Node runningOutOfVariableNamesNode = aN.right;
                            Node roovnnLeftChild = runningOutOfVariableNamesNode.left;
                            runningOutOfVariableNamesNode.left = del.left;
                            runningOutOfVariableNamesNode.right = del.right;
                            aN.right = roovnnLeftChild;
                            n.left = runningOutOfVariableNamesNode;
                        }
                    }
                }
                else {
                    Node del = n.right;
                    if (del.left == null && del.right == null){
                        n.right = null;
                    }
                    else if ((del.left != null && del.right == null) || (del.right != null && del.left == null)){
                        if (del.right == null){
                            n.right = del.left;
                        }
                        else{
                            n.right = del.right;
                        }
                    }
                    else{
                        if (del.left.right == null){
                            del.left.right = del.right;
                            n.right = del.left;
                        }
                        else{
                            Node aN = removeDoubleTreeHelper(del.left);
                            Node runningOutOfVariableNamesNode = aN.right;
                            Node roovnnLeftChild = runningOutOfVariableNamesNode.left;
                            runningOutOfVariableNamesNode.left = del.left;
                            runningOutOfVariableNamesNode.right = del.right;
                            aN.right = roovnnLeftChild;
                            n.right = runningOutOfVariableNamesNode;
                        }
                    }
                }
            }
        }

        removeHelperTwo(rPrev.key, root);

    }

    //precondition: r must be defined
    //postcondition: helps remove by returning a node where node.right is defined but node.right.right is not
    private Node removeDoubleTreeHelper(Node r){
        if (r.right.right == null){
            return r;
        }
        else return removeDoubleTreeHelper(r.right);
    }

    //precondition: key and r must be defined
    //postcondition: helps remove by returning a node that has one of its children's value as key
    private Node removeHelper(int key, Node r) {
        if (r.left != null && r.left.key == key) return r;
        else if (r.right != null && r.right.key == key) return r;
        else if (r.key > key){
            return removeHelper(key, r.left);    
        }
        else {
            return removeHelper(key, r.right);
        }

    }

    private void removeHelperTwo(int key, Node r){
        if (r.key > key) removeHelperTwo(key, r.left);    
        else if (r.key < key) removeHelperTwo(key, r.right);
        if (Math.abs(balance(r)) > 1){
            if (balance(r) > 1){
                Node p = null;
                if (!r.equals(root)) p = removeHelper(r.key, root);
                if (r.right.right == null){
                    rotateRight(r.right, r);
                    rotateLeft(r, p);

                }
                else{
                    rotateLeft(r, p);
                }
            }
            else{
                System.out.println("pre prev: " + r.key);
                Node p = null;
                if (!r.equals(root)) p = removeHelper(r.key, root);
                if (r.left.left == null){
                    rotateLeft(r.left, r);
                    rotateRight(r, p);
                }
                else {
                    rotateRight(r, p);
                }
            }
        }
    }


    //precondition: out, root, and tree is defined
    //postcondition: returns a string of every value in the tree going from left to right, up to down
    public String toString(){
        String str = "";
        
        
        toStringHelper(root, 0);

        for (int row = 0; row < out.size(); row++){
            for (int col = 0; col < out.get(row).size(); col++){
                if (str.equals("")) str = "" + out.get(row).get(col);
                else str = str + " " + out.get(row).get(col);
            }
        }

        out.clear();

        return str;
    }

    //precondition: n and level must be defined
    //postcondition: helps toString method by defining the 2d array list "out" by having each row be the specific level in the tree and have it read from left to right in each row
    private void toStringHelper(Node n, int level){
        if (n.equals(root)){
            toStringArrayListAdder(n, level);   
        }
        if (n.left != null){
            toStringArrayListAdder(n.left, level+1);
            toStringHelper(n.left, level+1);
        }
        if (n.right != null){
            toStringArrayListAdder(n.right, level+1);
            toStringHelper(n.right, level+1);
        }
    }

    //precondition: n, out, and level are defined
    //postcondition: helps toString by actually adding the specific node's value to the correct sport in the arraylist
    private void toStringArrayListAdder(Node n, int level){
        if (out.size() == level){
            out.add(new ArrayList<Integer>());
            out.get(level).add(n.key);
        }
        else {
            out.get(level).add(n.key);
        }
    }

    //precondition: subRoot and prev are defined and subRoot is a child of prev. prev can be null only if it is root
    //postcondition: rotates subRoot to the left
    public void rotateLeft(Node subRoot, Node prev){
        Node replacer = subRoot.right; // 2
        subRoot.right = replacer.left; // null
        replacer.left = subRoot; // 1
        if (subRoot.key == root.key) root = replacer;
        else{
            if (prev.right != null && prev.right.equals(subRoot)) prev.right = replacer;
            else prev.left = replacer;
        }
    }

    //precondition: subRoot and prev are defined and subRoot is a child of prev. prev can be null only if it is root
    //postcondition: rotates subRoot to the right
    public void rotateRight(Node subRoot, Node prev){
        Node replacer = subRoot.left;
        subRoot.left = replacer.right;
        replacer.right = subRoot;
        if (subRoot.equals(root)) root = replacer;
        else{
            if (prev.right != null && prev.right.equals(subRoot)) prev.right = replacer;
            else prev.left = replacer;
        }
    }

    //precondition: tree and node are defined
    //postcondition: returns the depth starting from the node inputted
    private int height(Node node){
        if (node == null) return 0;
        heightHelper(node, height);
        int ret = max + 1;
        max = 0;
        height = 0;
        return ret;
    }

    //precondition: tree and node are defined
    //postcondition: sets max as the corrent depth of the node
    private void heightHelper(Node node, int height){
        boolean wentLeft = false;
        if (node.left != null){
            height++;
            heightHelper(node.left, height);
            wentLeft = true;
        }
        if (wentLeft){
            if (height > max) max = height;
            height--;
        }
        if (node.right != null){
            height++;
            heightHelper(node.right, height);
        }
        if (height > max) max = height;
    }

    //Precondition: The inputted node is defined
    //Postcondition: Returns the balance value of the node
    private int balance(Node node){
        return height(node.right) - height(node.left);
    }

    //Run
    public static void main (String[] args){

        BST tree = new BST(100);

        tree.insert(50);
        tree.insert(200);
        tree.insert(60);
        tree.insert(300);
        tree.insert(70);
        tree.insert(400);
        tree.insert(80);
        System.out.println(tree.toString());
        tree.remove(400);
        System.out.println(tree.toString());


    }

}