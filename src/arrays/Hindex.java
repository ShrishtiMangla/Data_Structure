
package arrays;
import java.util.*;
public class Hindex {
    public static int hIndex(int[] cit) {
        int n = cit.length;
        Arrays.sort(cit);

        for(int i=n-1; i>=0 ; i--){
            int paper = n-i;
            if(paper>=cit[i]){
                return cit[i];
            }
        }

        return 0;
    }
    public static void main(String[] args) {
        int[] citations = {1,3,1};

        int ans = hIndex( citations);
        System.out.println(ans);
    }
}
