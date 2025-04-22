package bitManipulation;

public class clearBit {
    public static void clear(int n , int pos){
        int mask = 1 << pos;
        System.out.println(n&~(mask));
    }
    public static void cleariBits(int n , int i){
        int mask = (-1)<<i;
        System.out.println(n& mask);
    }
    public static void clearRange(int n , int i , int j){
        int a = (-1)<<j+1;
        int b=  (1<<i)-1; //~((-1)<<i)
        int mask = a|b;
        System.out.println(n&mask);
    }
    public static boolean isPowerOf(int n){
        return (n&(n-1))==0;
    }
    public static void main(String[] args) {
        int pos = 2;
        int n = 0b10010;
        System.out.println(n);
        clear(n,pos);
        int i=2;
        cleariBits(n,i);
        int j =7;
        clearRange(n,i,j);
        boolean b = isPowerOf(n);
        System.out.println(b);
    }
}
