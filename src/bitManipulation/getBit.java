package bitManipulation;

public class getBit {
    public static void main(String args[]){
        int pos = 4;
        int n = 0b11010100;
        int mask = 1 << pos;
        if((n & mask )== 0){
            System.out.println("0");
        }
        else{
            System.out.println("1");
        }
    }
}
