package bitManipulation;

public class reverseBits {
    public static void main(String[] args) {
        int n = 0b11111111111111111111111111111101;
        int ans = 0;

        for (int i = 0; i < 32; i++) {
            ans = (ans << 1) | (n & 1); // take the last bit of n and add it to ans
            n = n >> 1;                 // shift n right to process the next bit
        }

        System.out.println(ans); // prints the reversed bit integer
    }
}
