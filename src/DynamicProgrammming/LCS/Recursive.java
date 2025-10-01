package DynamicProgrammming.LCS;

public class Recursive {
    public static String LongCommSubseq(String x, String y ,int m , int n){

        //base case
        if(n==0||m==0) return "" ;

        if (x.charAt(m - 1) == y.charAt(n - 1)) {
            return LongCommSubseq(x, y, m - 1, n - 1) + x.charAt(m - 1);
        } else {
            String s1 = LongCommSubseq(x, y, m - 1, n);
            String s2 = LongCommSubseq(x, y, m, n - 1);
            return (s1.length() > s2.length()) ? s1 : s2;
        }

    }
    public static void main(String[] args) {
        String x = "abcgfjlm";
        String y= "abcdemr";
        int m = x.length();
        int n= y.length();

        String s =LongCommSubseq( x,  y ,m,n);
        System.out.println(s);

    }
}
