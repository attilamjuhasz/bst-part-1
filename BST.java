class BST {

    private Node root;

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

        if (root.key == key){
            if (root.left == null) return;
            else root = deleteMain(root.left);
        }

    }

    private Node deleteMain(Node r){
        if (r.right == null){
            return r;
        }
    }

    public String toString(){
        
    }

    public static void main (String[] args){


        Node root = new Node(5);

        BST tree = new BST(root);

        tree.insert(6);
        tree.insert(2);
        tree.insert(-2);
        tree.insert(10);
        tree.insert(4);
        
        System.out.println(tree.search(-2));
        System.out.println(tree.search(2));
        System.out.println(tree.search(4));
        System.out.println(tree.search(5));
        System.out.println(tree.search(6));
        System.out.println(tree.search(10));
        System.out.println(tree.search(0));
    }

}