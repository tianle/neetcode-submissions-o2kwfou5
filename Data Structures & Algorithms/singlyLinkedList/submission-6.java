class LinkedList {
    class node {
        int val;
        node next;
        public node (int val, node next){
            this.val = val;
            this.next = next;
        }
    }
    node head;
    public LinkedList() {
        head = new node (0, null);
    }

    public int get(int index) {
        node cur = head;
        for (int i =0 ; i <= index; i++){
            if (cur !=null){
                cur = cur.next;
            }
            else{
                return -1;
            }
        }
        if (cur != null){
            return cur.val;
        }
        else{
            return -1;
        }

    }

    public void insertHead(int val) {
        node temp = head.next;
        node n = new node (val,temp);
        head.next = n;
        n.next = temp;
        System.out.println(getValues().toString());
    }
    // 1 - >2
    public void insertTail(int val) {
        node temp = head;
        while (temp.next != null){
            temp = temp.next;
        }
        temp.next = new node (val, null);
        System.out.println(getValues().toString());
    }

    public boolean remove(int index) {
        node cur = head;
        node prev = null;

        System.out.println(getValues().toString());
        for (int i = 0 ; i <= index; i++){
            if (cur !=null){
                prev = cur;
                cur = cur.next; // cur == null

            }
            else{
                return false;
            }
        }
        if (cur == null) {
            return false;
        }
        prev.next = cur.next;
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> list = new ArrayList<>();
        node n = head.next;
        while (n!=null){
            list.add (n.val);
            n = n.next;
        }
        return list;
    }
}
