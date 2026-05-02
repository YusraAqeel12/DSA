//Implement Stack using array

public class StackArrayImp {
    public static class Stack {
        int arr[] = new int[5];
        int idx = 0; 

        // Push
        //Push Method
        //Array ka iterator rakhna paray gaa which is var jo batai size kitna hai 
        //push karay toh wo aagay barhay
        public void push(int x) {
            if (idx == arr.length) {
                System.out.println("Stack Overflow! Cannot push " + x);
                return;
            }
             arr[idx] = x ; //arr of idx mai apnay element ko daaldo
            idx ++ ; //idex barhaado
        }

        // Peek
        public int peek() {
            if (idx == 0) {
                System.out.println("The Stack is Empty");
                return -1;
            }
            return arr[idx - 1];
        }

        //Pop Method
        public int pop (){
            if(idx == 0){
                System.out.println("the Stack is Empty");
                 return -1;
            }
            int top =  arr[idx-1] ;//index aik element aagay hai , is sai pre element uthaa lo
            arr[idx-1]=0  ; //issko 0 banado
            idx-- ; //index ko peechayy karo
            return top;}

        // Display
        public void Display() {
            if (idx == 0) {
                System.out.println("Stack is Empty");
                return;
            }
            System.out.print("Stack elements: ");
            for (int i = 0; i < idx; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }

        //Size
        public int size(){
            return idx ; // array ka index 0 sai shuru hota hai
        }

        //Is Empty
        public boolean isEmpty(){
            if (idx == 0 ) {
                return true ;
                
            }
            else{
                return false ;
            }
        }

        //Is Full
        public boolean isFull(){
            if (idx == arr.length) {
                return true ;
                
            }
            else{
                return false ;
            }
        }
    }
    public static void main(String[] args) {
         Stack st = new Stack();
        st.push(5);
        st.push(6);
        st.push(7);
        st.push(8);
        st.push(9);
        st.Display(); 

        System.out.println("Stack size: " + st.size());

        System.out.println("Popped: " + st.pop());
        st.Display();

        System.out.println("Top element: " + st.peek());
        st.Display();
    }


}
