package recursion;

public class factorial {
    public static int fact (int n){
        if(n==0){
            return 1;
        }
        int ans =n * fact(n-1);
        return ans;
    }

    public static void main(String[] args) {

        int answer = fact(5);
        System.out.println(answer);

    }
}
