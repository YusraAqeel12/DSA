//Copy Contents ont one stack into another but in the same order
import java.util.Stack;

public class StackCollectionThird {
    public static void main(String[] args) {
        Stack <Integer> st = new Stack<>();
        st.push(5);
        st.push(6);
        st.push(7);
        st.push(8);
        Stack <Integer> rt = new Stack<>();
        System.out.println(st);
        while (st.size() >= 1) {
            st.peek() ;
            rt.push(st.peek()) ;
            st.pop() ;  
        }
        //System.out.println(rt);

        Stack <Integer> lt = new Stack<>();
         while (rt.size() >= 1) {
            rt.peek() ;
            lt.push(rt.peek()) ;
            rt.pop() ;  
        }
        System.out.println(lt);
        //Will need to make three stacks for this
        
    }
}
