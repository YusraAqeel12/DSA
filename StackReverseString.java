import java.util.Scanner;
import java.util.Stack;

public class StackReverseString {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in) ;
        //Enter Word
        System.out.println("Enter Word");
        String S = sc.nextLine() ;

        //Push all the caharcters of words into stack 
        Stack <Character> st = new Stack<>() ; 
        for(int i = 0 ; i < S.length(); i++){
            st.push(S.charAt(i)) ;

        }
        //Jab tak stack empty nahi hota sab elements ko pop karo and print karo
        while (!st.empty()) {
            System.out.println(st.pop());
            
        }
    }
}