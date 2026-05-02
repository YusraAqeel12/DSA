//Implement Stack Using LL
public class StackLLImpl {
    public static class Node {
        int data ;
        Node next ;

        Node (int data){
            this.data =data ;

        }
    }

    public static class Stack{
        Node head = null ; //Head maintain karingay jo kai null hai
        int size = 0 ;

        //Push Method
        public void push(int data){
            Node temp = new Node(data) ; //New Node banao temp karkai
            temp.next = head ; // temp ko point karwaado head ki taraf
            head=temp ; //head becomes temp 
            size++ ; //Push karnay kai saath size bhee increment karo

        }
        
        //Display Reverse
        public void displayrev(){
            Node temp = head ;
            while (temp !=null) {
                System.out.print(temp.data+" ");
                temp=temp.next ;
            }
            System.out.println();
        }

        //Size
        public int sizee(){
            return size ;

        }

        //Pop Method
        public int pop(){
            if(head == null){
                System.out.println("List is empty");
                return -1 ;

            }
            int top = head.data ;
            head=head.next;// Change head
            size-- ;
            return top ;
        }

        //Peek
        public int peek (){
            if (head == null) {
                System.out.println("The List is empty");
                
            }
            int top = head.data ;
            return top ;
        }

        //Is Empty
        public boolean isempty(){
            if (head == null) {
                return true ;
            }
            return false ;
        }

        public void displayrec(Node h){
            if (h == null) {
                return ;
            }
            
            displayrec(h.next);
            System.out.print(h.data+"");
        }

        public void display(){
            displayrec(head) ;


        }
    
    
    }


    public static void main(String[] args) {
    Stack st = new Stack() ;
    st.push(10);
    st.push(20);
    st.push(30);
    st.display();    // 30 20 10
    System.out.println("Top: " + st.peek()); // 30
    System.out.println("Popped: " + st.pop()); // 30
    st.display();  
    System.out.println(st.sizee());
    
        
    }
    
}
