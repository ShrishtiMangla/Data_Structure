package recursion;

public class friendsPairing {
    public static int pairing(int n){
        if(n==1 || n==2){
            return n;
        }
        int s = pairing(n-1);
        int p = pairing(n-2) * (n-1);
        int totways = s + p;
        return totways;
    }

    public static void main(String[] args) {
        System.out.println(pairing(4));
    }
}
