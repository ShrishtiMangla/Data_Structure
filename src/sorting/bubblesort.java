package sorting;

import java.util.Arrays;

public class bubblesort {
    public static void main(String[] args) {
        int[] arr = {64, 34, 25, 12, 22};
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int swaps=0;
            for (int j = 0; j < n - i - 1; j++){
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    }  
                    if(swaps==0){
                        break;
                    } 
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
