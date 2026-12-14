class MyCircularDeque {
    class Node{
        int val;
        Node prev;
        Node next;
        Node(int d){
            this.val = d;
        }
    }
    int size; 
    Node head;
    Node tail;
    int max_size;
    public MyCircularDeque(int k) {
        size = k;
        max_size = k;
    }
    
    public boolean insertFront(int value) {
        if(isFull()) return false;
        Node newNode = new Node(value);
        if(head == null){
            head = tail = newNode;
        }
        else{
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
        }
        size--;
        return true;
    }
    
    public boolean insertLast(int value) {
        if(isFull()) return false;
        Node newNode = new Node(value);
        if(head == null){
            head = tail = newNode;
        }
        else{
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
        }
        size--;
        return true;
    }
    
    public boolean deleteFront() {
        if(isEmpty()) return false;
        if(head == tail){
            head = tail = null;
        }
        else{
        head = head.next;
        head.prev = null;
        }
        size++;
        return true;
    }
    
    public boolean deleteLast() {
        if(isEmpty()) return false;
        if(head == tail){
            head = tail = null;
        }
        else{
        tail = tail.prev;
        tail.next = null;
        }
        size++;
        return true;
    }
    
    public int getFront() {
        if(isEmpty()) return -1;
        return head.val;
    }
    
    public int getRear() {
        if(isEmpty()) return -1;
        return tail.val;
    }
    
    public boolean isEmpty() {
        return size == max_size;
    }
    
    public boolean isFull() {
        return size == 0;
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */