public class Circul{
    Node tail = null;   
        int size = 0;
        public int first(){
            return tail.next.data;
        }
        public void rotate(){
            tail = tail.next;
        }
        void addFirst(int e){
            Node newest = new Node(e);
            if (size == 0){
                tail=newest;
                tail.next = tail;
            }else{
                newest.next = tail.next;
                tail.next = newest;
            }
            size++;
        }
        void addLast(int e){
            addFirst(e);
            tail = tail.next;
        }
        int removeFirst(){
            Node head = tail.next;
            if(head == tail){
                tail = null;
            }
            else{
                tail.next = head.next;
            }
            size--;
            return head.data;
        }
        public void print(){
            Node walk = tail.next;
            for (int k = 0; k< size ; k++){
                System.out.print(walk.data + "-> ");
                walk = walk.next;
            }
            System.out.println("(back to "+ first() + ")");
        }
}
