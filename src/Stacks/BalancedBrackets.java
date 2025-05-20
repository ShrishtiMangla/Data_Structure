package Stacks;
import java.util.*;

public class BalancedBrackets {

    public static void main(String[] args) {
        Stack<Character> st = new Stack<>();
        String s = "()(()())";
        int n = s.length();

        boolean flag = true;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                st.push(ch);
            } else {
                if (st.size() == 0) {
                    flag=false;
                    System.out.println(flag);
                    return ;
                }
                if (st.peek() == '(') {
                    st.pop();
                }
            }

        }

        if (st.size() > 0) {
            flag=false;
            System.out.println(flag);
            return ;
        }
        else{
            flag=true;
            System.out.println(flag);
            return ;
        }


    }
}

