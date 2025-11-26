class LinkedList {
    Node head;
    
    public LinkedList() {
        this.head = null;
    }
    
    public void add(int value) {
        Node newNode = new Node(value);
        
        if (head == null) {
            head = newNode;
            return;
        }
        
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }
    
    public void addFirst(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
    }
    
    public boolean remove(int value) {
        if (head == null) {
            return false;
        }
        
        if (head.data == value) {
            head = head.next;
            return true;
        }
        
        Node current = head;
        while (current.next != null) {
            if (current.next.data == value) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        
        return false;
    }
    
    public boolean contains(int value) {
        Node current = head;
        
        while (current != null) {
            if (current.data == value) {
                return true;
            }
            current = current.next;
        }
        
        return false;
    }
    
    public void printList() {
        if (head == null) {
            System.out.println("Seznam je prázdný");
            return;
        }
        
        Node current = head;
        System.out.print("Seznam: ");
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }
    

    // Bonuuus
    public int size() {
        int count = 0;
        Node current = head;
        
        while (current != null) {
            count++;
            current = current.next;
        }
        
        return count;
    }
    
    public void clear() {
        head = null;
    }
}