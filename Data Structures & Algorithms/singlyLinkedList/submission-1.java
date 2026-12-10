class LinkedList {

    private static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;

    public LinkedList() {
        head = new Node(-1);
        tail = head;
    }

    public int get(int index) {
        Node curr = head.next;
        int i = 0;
        while (curr != null) {
            if (i == index) {
                return curr.val;
            }
            i++;
            curr = curr.next;
        }
        return -1;
    }

    public void insertHead(int val) {
        Node newNode = new Node(val);
        newNode.next = head.next;
        head.next = newNode;
        if (newNode.next == null) {
            tail = newNode;
        }
    }

    public void insertTail(int val) {
        tail.next = new Node(val);
        tail = tail.next;
    }

    public boolean remove(int index) {
        if (index < 0) {
            return false;
        }
        Node prev = head;
        int i = 0;
        while (i < index && prev != null) {
            i++;
            prev = prev.next;
        }
        
        if (prev == null || prev.next == null) {
            return false;
        }
        if (prev.next == tail) {
            tail = prev;
        }
        prev.next = prev.next.next;
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> res = new ArrayList<>();
        Node curr = head.next;
        while (curr != null) {
            res.add(curr.val);
            curr = curr.next;
        }
        return res;
    }
}