package recursion;

public class sum {
    public static int sumofn (int n){
        if(n==1){
            return 1;
        }
        int ans =n + sumofn(n-1);
        return ans;
    }

    public static void main(String[] args) {

        int answer = sumofn(5);
        System.out.println(answer);

    }
}
