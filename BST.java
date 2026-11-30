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

        if (r == null) r = new Node(key);
        //else if (r.key == key) root;

        else if (r.key > key) insertHelper(key, r.left);
        else if (r.key < key) insertHelper(key, r.right);

        System.out.println(r.key);
    }

    boolean search(int key){

    }

    int remove(int key){

    }

    public String toString(){
        
    }

    public static void main (String[] args){


        Node root = new Node(5);

        BST tree = new BST(root);

        tree.insert(6);
        System.out.println(root.right);
    }

}