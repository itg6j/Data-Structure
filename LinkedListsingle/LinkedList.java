public class LinkedList{
    Node head = null;
    Node tail = null;
    int size = 0;
    public void addFirst(int e){
        Node newest = new Node(e);
        newest.next = head;
        head = newest;
        if (size == 0){
            tail=head;
        }
        size++;
    } 
    public void addLast(int e){
        Node newest = new Node(e);
        if(size == 0){
            head = newest;
        }else{
            tail.next = newest;
        }
        tail = newest;
        size ++;
    }
    public int removeFirst(){
        int answer = head.data;
        head = head.next;
        size--;
        if(size == 0){
            tail = null;
        }
        return answer;
    }
    public int removeLast(){
        if (size == 1){
            return removeFirst();
        }
        Node walk = head;
        while(walk.next != tail){
            walk = walk.next;
        }
        int answer = tail.data;
        walk.next = null;
        tail = walk;
        size--;
        return answer;
    }
    public void print(){
        Node walk = head;
        while(walk != null){
            System.out.print(walk.data+"->");
            walk = walk.next;
        }
        System.out.println("null");
    }
}
