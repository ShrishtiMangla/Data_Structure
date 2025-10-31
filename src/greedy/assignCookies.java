package greedy;

import java.util.Arrays;

public class assignCookies {
    public static int helper(int[] g, int[] s){
        int count=0;
        int i = 0 , j=0;
        System.out.println("abc func");
        while(i < g.length && j < s.length){
                if( s[j]>=g[i] ){

                    j++;
                    i++;
                    count++;
                }else{
                    j++;
                }

        }
        System.out.println("abc func end");
        return count;
    }
    public static void main(String[] args) {
        int [] g = {1,2,3};
        int[] s = {1,1};
        Arrays.sort(g);
        Arrays.sort(s);
        System.out.println("abc main");
        int ans = helper( g ,s );
        System.out.println(ans);
    }
}
