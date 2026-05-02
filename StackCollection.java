//Stack Collection framework

import java.util.Stack;

public class StackCollection { 
    public static void main(String[] args) {
        Stack < Integer > st = new Stack<>() ;
        st.push(5) ;
        st.push(6) ;
        st.push(7) ;
        System.out.println(st);
        System.out.println(st.peek());
        st.pop();
        System.out.println(st);
        System.out.println(st.size());
        System.out.println(st.isEmpty());
                 
    }
}
