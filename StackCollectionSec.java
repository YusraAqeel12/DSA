/*Copy contents on one stack into another stack */

import java.util.Stack;

public class StackCollectionSec {
    public static void main(String[] args) {
        Stack <Integer> st = new Stack<>() ;
        st.push(5);
        st.push(6);
        st.push(7);
        st.push(8);

        Stack <Integer> rt = new Stack<>();  //Make a new stack
        System.out.println(st);  // This is Stack One

        while (st.size() >=  1) {
//Stack one ka first element peek karo usko second stack mai push kar and stack one ko pop kardo
            st.peek() ;
            rt.push(st.peek()) ;
            st.pop() ;
            
        }
        
        System.out.println(rt);

    }
}
