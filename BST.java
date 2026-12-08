import java.util.ArrayList;

class BST {

    private Node root;
    private ArrayList<ArrayList<Integer>> out = new ArrayList<>();

    public BST()
    {
         root = null;
    }

    public BST(Node root) {
        this.root = root;
    }

   

    void insert(int key){
        insertHelper(key, root);
    }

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

    boolean search(int key){

        return searchHelper(key, root);        

    }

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

    void remove(int key){

        if (search(key)){
            if (root.key == key){
                if (root.left == null) root = root.right;
                else {
                    if (root.left.right == null) root = root.left;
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
                        }
                        else{
                            Node aN = removeDoubleTreeHelper(del.left);
                            Node runningOutOfVariableNamesNode = new Node(aN.right.key);
                            n.left = runningOutOfVariableNamesNode;
                            runningOutOfVariableNamesNode.left = aN;
                            runningOutOfVariableNamesNode.right = del.right;
                        }
                    }
                }
                else {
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
                        }
                        else{
                            Node aN = removeDoubleTreeHelper(del.left);
                            Node runningOutOfVariableNamesNode = new Node(aN.right.key);
                            n.left = runningOutOfVariableNamesNode;
                            runningOutOfVariableNamesNode.left = aN;
                            runningOutOfVariableNamesNode.right = del.right;
                        }
                    }
                }
            }
        }

        

    }

    private Node removeDoubleTreeHelper(Node r){
        if (r.right.right == null){
            return r;
        }
        else return removeDoubleTreeHelper(r.right);
    }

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

    private Node removeHelperTwo(Node n){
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
            }
            else{
                Node aN = removeDoubleTreeHelper(del.left);
                Node runningOutOfVariableNamesNode = new Node(aN.right.key);
                n.left = runningOutOfVariableNamesNode;
                runningOutOfVariableNamesNode.left = aN;
                runningOutOfVariableNamesNode.right = del.right;
            }
        }
    }
    

    public String toString(){
        String str = "";
        
        
        toStringHelper(root, 0);

        for (int row = 0; row < out.size(); row++){
            for (int col = 0; col < out.get(row).size(); col++){
                if (str.equals("")) str = "" + out.get(row).get(col);
                else str = str + " " + out.get(row).get(col);
            }
        }

        return str;
    }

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

    private void toStringArrayListAdder(Node n, int level){
        if (out.size() == level){
            out.add(new ArrayList<Integer>());
            out.get(level).add(n.key);
        }
        else {
            out.get(level).add(n.key);
        }
    }

    public static void main (String[] args){


        Node root = new Node(100);

        BST tree = new BST(root);

        tree.insert(50);
        tree.insert(200);
        tree.insert(25);
        tree.insert(75);
        tree.insert(60);
        tree.insert(90);
        tree.insert(80);
        tree.insert(95);
        tree.insert(77);
        tree.insert(85);
        tree.insert(95);
        tree.insert(91);
        tree.insert(97);
        
        // tree.remove(95);
        // //System.out.println(tree.root.left.right.right.right.right.key);
        // System.out.println(tree.root.left.right.right.right.key);

        System.out.println(tree.toString());
    }

}