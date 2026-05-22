public class BST<I extends Comparable<I>, T>{

    class BSTNode {
        private I index;
        private T data;
        private BSTNode left;
        private BSTNode right;

        /**
         * Default constructor. Sets all instance variables to be null.
         */
        public BSTNode() {
            index = null;
            data = null;
            left = null;
            right = null;
        }

        /**
         * Constructor. Sets data and index to be _data and _index respectively.
         */
        public BSTNode(I _index, T _data) {
            index = _index;
            data = _data;
            left = null;
            right = null;
        }

        /**
         * Returns the index stored in this node.
         */
        public I getIndex() {
            return this.index;
        }

        /**
         * Returns the data stored in this node.
         */
        public T getData() {
            return this.data;
        }

        /**
         * Updates the data in this node to the specified value.
         */
        public void setData(T d) {
            this.data = d;
        }

        /**
         * Returns a string representation of the node, indicating its index and data.
         */
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("index:\t");
            sb.append(String.valueOf(this.index));
            sb.append(",\tdata:\t");
            sb.append(String.valueOf(this.data));
            sb.append("\n");
            return String.valueOf(sb);
        }
    }

    private BSTNode root;
    private int size;

    /**
     * Constructor. Initializes an empty BST with root set to null and size set to 0.
     */
    public BST() {
        root = null;
        size = 0;
    }

    /**
     * Performs an in-order traversal of the BST and records indices and data values.
     */
    private String inOrderTraversal(BSTNode node) {

        if (node == null) {
            return "";
        }
        StringBuilder traversal = new StringBuilder();
        if (node.left != null){
            traversal.append(inOrderTraversal(node.left));
        }

        traversal.append(node.toString());
        if (node.right != null){
            traversal.append(inOrderTraversal(node.right));
        }
        return traversal.toString();
    }

    /**
     * Returns a string representation of the entire BST using in-order traversal.
     */
    public String toString() {
        StringBuilder sb = new StringBuilder("In-order Traversal of the BST ...\n==================\n");
        sb.append(this.inOrderTraversal(this.root));
        return String.valueOf(sb);
    }

    /**
     * Returns the size of the BST, i.e., the number of valid nodes.
     */
    public int getSize() {
        return this.size;
    }

    /**
     * Adds a new node with the specified index and data to the BST.
     */
    public void addNode(I _index, T _data) {

    BSTNode toInsert = new BSTNode(_index, _data);

    // Empty tree
    if (this.root == null) {
        this.root = toInsert;
        this.size++;
        return;
    }

    BSTNode checkNode = this.root;

    while (true) {
        int comparison = _index.compareTo(checkNode.index);
        // Duplicate key
        if (comparison == 0) {
            throw new IllegalArgumentException(
                "BST does not support duplicate indices"
            );
        }

        // Go left
        else if (comparison < 0) {

            if (checkNode.left == null) {
                checkNode.left = toInsert;
                this.size++;
                return;
            }
            checkNode = checkNode.left;
        }

        // Go right
        else {

            if (checkNode.right == null) {
                checkNode.right = toInsert;
                this.size++;
                return;
            }

            checkNode = checkNode.right;
            }
        }
    }

    /**
     * Searches for a node with the specified index in the BST.
     */
    public BSTNode searchNode(I _index) {
        if (_index == null){
            throw new NullPointerException(
                    "searchNode(I _index): _index is null"
            );
        }
        BSTNode checkNode = this.root;
        while (checkNode != null){
            if (checkNode.index.compareTo(_index) == 0){
                return checkNode;
            }
            else if (_index.compareTo(checkNode.index) < 0){
                checkNode = checkNode.left;
            }
            else{
                checkNode = checkNode.right;
            }
        }
        return null;
    }

    /**
     * Removes a node with the specified index from the BST.
     */
    public void removeNode(I _index) throws IllegalArgumentException {
        if (_index == null){
            throw new NullPointerException(
                    "removeNode(I _index): _index is null"
            );
        }
        BSTNode parentNode = null;
        BSTNode checkNode = this.root;
        while (checkNode != null){
            if (checkNode.index.compareTo(_index) == 0){
                if (checkNode.left == null && checkNode.right == null){

                    if (parentNode == null){
                        this.root = null;
                    }

                    else if (parentNode.left == checkNode){
                        parentNode.left = null;
                    }

                    else{
                        parentNode.right = null;
                    }
                    this.size--;
                    return;
                }
                else if (checkNode.right == null) {

                    if (parentNode == null){
                        this.root = checkNode.left;
                    }

                    else if(parentNode.left == checkNode){
                        parentNode.left = checkNode.left;
                    }

                    else{
                        parentNode.right = checkNode.left;
                    }

                    this.size--;
                    return;
                }

                else if (checkNode.left == null){

                    if (parentNode == null){
                        this.root = checkNode.right;
                    }

                    else if(parentNode.left == checkNode){
                        parentNode.left = checkNode.right;
                    }

                    else {
                        parentNode.right = checkNode.right;
                    }

                    this.size--;
                    return;
                }
                else {
                    BSTNode successorParent = checkNode;
                    BSTNode successor = checkNode.right;
                    while (successor.left != null) {
                        successorParent = successor;
                        successor = successor.left;
                    }
                    checkNode.index = successor.index;
                    checkNode.data = successor.data;
                    if (successorParent == checkNode) {
                        successorParent.right = successor.right;
                    }
                    else {
                        successorParent.left = successor.right;
                    }
                    this.size--;
                    return;
                }

            }
            else if(checkNode.index.compareTo(_index) < 0){
                parentNode = checkNode;
                checkNode = checkNode.right;
            }
            else{
                parentNode = checkNode;
                checkNode = checkNode.left;
            }
        }
        throw new IllegalArgumentException("removeNode(I _index): No node with an index " + String.valueOf(_index)+" in the BST");
    }

    /**
     * Updates a node's data with a new value, given its index.
     */
    public void updateNode(I _index, T _newData) throws IllegalArgumentException {
        if (_index == null){
            throw new NullPointerException(
                    "updateNode(I _index, T _newData): _index is null"
            );
        }
        BSTNode target = searchNode(_index);
        if (target == null){
            throw new IllegalArgumentException("updateNode(I _index, T _newData): No node with an index " +String.valueOf(_index)+ " in the BST");
        }
        else{
            target.setData(_newData);
        }
    }

    
/************************************ GRADING CODE (DO NOT MODIFY) ************************************ */
    /**
     * Performs a pre-order traversal of the BST.
     */
    private void preOrderTraversal(BSTNode node, int[] idx, String[] arr, boolean dataFlag) {
        // DO NOT CHANGE THIS. THIS FOR TESTING PURPOSES
        if(node == null)
            return;

        if(dataFlag)
            arr[idx[0]] = String.valueOf(node.getData());
        else
            arr[idx[0]] = String.valueOf(node.getIndex());
        idx[0]++;
        
        preOrderTraversal(node.left, idx, arr, dataFlag);
        preOrderTraversal(node.right, idx, arr, dataFlag);
    }

    /**
     * Returns an array of data values in pre-order traversal order.
     * @return A String array containing the data values of all nodes in pre-order order
     */
    public String[] getDataArray() {
        /// DO NOT CHANGE THIS. THIS FOR TESTING PURPOSES
        String[] dataArr = new String[size];
        preOrderTraversal(this.root, new int[1], dataArr, true);
        return dataArr;
    }

    /**
     * Returns an array of index values in pre-order traversal order.
     * @return A String array containing the index values of all nodes in pre-order order
     */
    public String[] getIndexArray() {
        // DO NOT CHANGE THIS. THIS FOR TESTING PURPOSES
        String[] indexArr = new String[size];
        preOrderTraversal(this.root, new int[1], indexArr, false);
        return indexArr;
    }

/****************************************************************************************************** */

}
