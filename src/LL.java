public class LL <T>{
    //Inbred class LLnode
    class LLNode{
        private String index;
        private T data;
        private LLNode next;

        public LLNode(){
            index = null;
            data = null;
            next = null;
        }

        public LLNode(String _index, T _data){
            index = _index;
            data = _data;
            next = null;
        }

        public String getIndex(){
            return index;
        }

        public T getData(){
            return data;
        }

        public void setData(T d){
            data = d;
        }
    }

    //LL instance stuff

    private LLNode head;

    private LLNode tail;

    private int length;

    // LL methods

    public LL(){
        tail = new LLNode();
        head = new LLNode();
        head.next = tail;
        length = 0;

    }

    public String toString(){
        StringBuilder sb = new StringBuilder("print the series ...\n==================\n");
        LLNode current = head.next;
        while (current != tail){
            sb.append(current.getIndex());
            sb.append("\t: ");
            sb.append(current.getData());
            sb.append("\n");

            current = current.next;
        }
        return sb.toString();
    }

    public int getLength(){
        return length;
    }

    public String[] getDataArray(){
        LLNode current = head.next;
        String[] dataArray = new String[length];
        for (int i = 0; i < length; i++){
            dataArray[i] = String.valueOf(current.getData());
            current = current.next;
        }
        return dataArray;
    }

    public String[] getIndexArray(){
        LLNode current = head.next;
        String[] indexArray = new String[length];
        for (int i = 0; i < length; i++){
            indexArray[i] = String.valueOf(current.getIndex());
            current = current.next;
        }
        return indexArray;
    }

    public void appendNode(String _index, T _data){
        if (_index == null || _index.isEmpty()){
            _index = String.valueOf(length);
        }

        LLNode payload = new LLNode(_index, _data);
        LLNode current = head;
        while (current.next != tail){
            current = current.next;
        }
        payload.next = tail;
        current.next = payload;
        length++;
    }

    public LLNode searchNode(String _index){
        LLNode current = head.next;
        while (current != tail){
            if (_index.equals(current.getIndex())){
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public void removeNode(String _index){
        LLNode current = head;
        while (current.next != tail){
            if (_index.equals(current.next.getIndex())){
                current.next = current.next.next;
                length--;
                return;
            }
            current = current.next;
        }
        throw new IllegalArgumentException(
                "removeNode(String _index): No node with an index "
                        + _index + " in the list"
        );
    }

    public void updateNode(String _index, T value){
        LLNode edit = this.searchNode(_index);
        if (edit == null){
            throw new IllegalArgumentException("updateNode(String _index, T value): No node with an index "+_index+ " in the list");
        }
        edit.setData(value);
    }
}
