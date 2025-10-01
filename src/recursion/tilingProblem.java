package recursion;
//amazon
public class tilingProblem {
    public static int tiling(int n) {//floor length -n breadth 2
        //base case
        if (n == 0 || n == 1) return 1;

        int totalways = tiling(n - 1) + tiling(n - 2);

        return totalways;
    }

    public static void main(String[] args) {
        int ans = tiling(5);
        System.out.println(ans);
    }
}
