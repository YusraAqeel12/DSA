import java.util.Scanner;
import java.util.Stack;

public class StackBalanced {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == '(') {
                st.push(ch);   // push opening
            } 

            /*Pop only when a matching closing bracket comes
When you see a closing bracket ), check if the stack has something to match.
If stack is empty → ❌ not balanced.
If stack top is a matching ( → ✅ pop it. */           
            else if (ch == ')') {
                if (st.isEmpty()) { // nothing to match with
                    System.out.println("Not Balanced");
                    return;
                }
                st.pop();  // found a matching '('
            }
        }

        // after processing all characters
        if (st.isEmpty()) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }
    }
}
/*Stack works like a waiting room for brackets.

Open bracket goes in the stack.

Closing bracket removes one from stack.

If at the end no one is left waiting → ✅ Balanced.

If anyone is left (or closing comes without opening) → ❌ Not Balanced. */