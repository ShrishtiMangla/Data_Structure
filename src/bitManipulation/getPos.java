package bitManipulation;

public class getPos {
    public static void main(String args[]){
        int pos = 3;
        int n = 1011010100;
        int mask = 1 << pos;
        if((n & mask )== 0){
            System.out.println("0");
        }
        else{
            System.out.println("1");
        }
    }
}
