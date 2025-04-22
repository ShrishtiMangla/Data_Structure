package bitManipulation;

public class addBinary {
    public static void add(String a, String b){
        int i = a.length() -1;
        int j = b.length() -1;
        StringBuilder res = new StringBuilder();
        int carry=0;
        while (i >= 0 || j >= 0 || carry != 0) {
            int bitA = (i >= 0) ? a.charAt(i) - '0' : 0;
            int bitB = (j >= 0) ? b.charAt(j) - '0' : 0;

            int sum = bitA + bitB + carry;
            res.append(sum % 2);
            carry = sum / 2;

            i--;
            j--;
        }

        res=res.reverse();
        System.out.println(res.toString());

    }
    public static void main(String[] args) {
        String a = "1010";
        String b = "1011";
        add(a,b);
    }
}
