package greedy;

import java.util.Arrays;
import java.util.Comparator;

public class fractionalKnapsack {
    public static void main(String[] args) {
        int[] value = {60,100,120};
        int[] weight= {10,20,30};
        int w= 50;

        int[][] ratio = new int[3][3];

        for(int i=0; i<3 ; i++){
            ratio[i][0]=value[i]/weight[i];
            ratio[i][1]= value[i];
            ratio[i][2]= weight[i];
        }
        int maxVal=0;
        //now sort
        Arrays.sort(ratio , Comparator.comparingDouble(o -> o[0]));


        for(int i=3-1 ; i>=0 ; i--){
            if(w>=ratio[i][2]){
                maxVal += ratio[i][1];
                System.out.println(maxVal);
                w=w-ratio[i][2];
            }
            else{
                maxVal+= w*ratio[i][0]; // ratio*weight
                System.out.println(maxVal);
            }
        }
        System.out.println(maxVal);

    }
}
