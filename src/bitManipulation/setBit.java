package bitManipulation;
public class setBit {
    public static void main(String[] args) {
        int pos = 3;  // 0-based index
        int n = 0b1010100;  // binary input

        int mask = 1 << pos;   // left shift 1 by 'pos' positions
        int ans = n | mask;    // set bit at position 'pos'

        System.out.println("Original (decimal): " + n);
        System.out.println("Modified (decimal): " + ans);
    }
}
