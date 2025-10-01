package recursion;

public class powerOptimised {
    public static int pow(int a, int n){
        //0(logn)
        if(n==0){
            return 1;
        }
        int half = pow(a,n/2);
        int full = half * half;

        //n is odd
        if(n%2!=0){
            full = full * a;
        }

        return full;
    }

    public static void main(String[] args) {
        int ans = pow(2,10);
        System.out.println(ans);
    }
}
