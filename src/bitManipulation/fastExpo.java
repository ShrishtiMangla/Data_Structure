package bitManipulation;

public class fastExpo {
    public static void expo(int a , int n){
        int ans=1;
        while (n > 0) {
            if((n&1)==1){
                ans=ans*a;
            }
            a=a*a;
            n=n>>1;
        }
        System.out.println(ans);
    }
    public static void main(String[] args) {
        int a = 3;
        int n = 5;
        expo(a, n);
    }
}
