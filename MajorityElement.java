package Tek_Pyramid;

import java.util.Arrays;

public class MajorityElement {
    public static void main(String[] args) {
        int[]a={2,2,1,2,3,2,2};
//        int[]a={1,2,3,4};
        System.out.println(Arrays.toString(a));

        int max=Integer.MIN_VALUE;
        int majorityElement=Integer.MIN_VALUE;

        for (int i = 0; i < a.length; i++) {
            int count=1;
            for (int j = i+1; j < a.length; j++) {
                if (a[i]==a[j]){
                    count++;
                }
            }
            if (count>max){
                max=count;
                majorityElement=a[i];
            }
        }
        if (max > a.length / 2) {
            System.out.println(majorityElement);
        } else {
            System.out.println(-1);
        }
    }
}
