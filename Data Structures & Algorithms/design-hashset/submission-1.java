class Node{
    int key;
    Node next;

    public Node(){
        key = -1; next = null;
    }

    public Node(int key , Node node){
        this.key = key;
        this.next = node;
    }

}


class MyHashSet {
    Node[] arr ;

    public MyHashSet() {
        arr = new Node[1000];
        for(int i = 0 ; i<1000 ; i++){
            arr[i] = new Node();
        }
    }
    
    public int hash(int key){
        return key % 1000; 
    }

    public void add(int key) {
        Node cur = arr[hash(key)];

        while(cur.next != null){
            if(cur.next.key == key) return;
            cur = cur.next;
        } 
        
        cur.next = new Node(key , null);
    }
    
    public void remove(int key) {
        Node cur = arr[hash(key)];

        while(cur.next != null){
            if(cur.next.key == key){
                arr[hash(key)].next = arr[hash(key)].next.next;
                return;
            }
            cur = cur.next;
        }
    }
    
    public boolean contains(int key) {
        Node cur = arr[hash(key)];
        while(cur.next != null){
            if(cur.next.key == key){
                return true;
            }
            cur = cur.next;
        }
        
        return false;
        
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */