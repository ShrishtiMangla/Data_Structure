package bitManipulation;

public class clearBit {
    public static void main(String[] args) {
        int pos = 4;
        int n = 0b010100;
        int mask = 1 << pos;
        System.out.println(n&~(mask));
    }
}
