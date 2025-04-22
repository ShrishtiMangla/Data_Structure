package strings;

import java.util.*;
public class toggle {
    public static void togglestring(StringBuilder s) {
        
        for (int i = 0; i < s.length(); i++) {
            char ch= s.charAt(i);
           int ascii = (int)ch;
           if(ascii>=65 && ascii<=90) {
                ascii+=32;
                char dh= (char)ascii;
                s.setCharAt(i, dh);
           }
           else if(ascii>=97 && ascii<=122) {
            ascii-=32;
            char dh= (char)ascii;
            s.setCharAt(i, dh);
            }
            else {
               System.out.println("shshs");
               continue;

                }
        }
        System.out.println(s);
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        
        StringBuilder str = new StringBuilder(sc.nextLine());
        togglestring(str);
    }
}
