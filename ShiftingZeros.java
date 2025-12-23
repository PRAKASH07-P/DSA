package Tek_Pyramid;

import java.util.Arrays;

public class ShiftingZeros {
    public static void main(String[] args) {
        int[]a={2,0,4,0,8,0,0,0,7};

        System.out.println(Arrays.toString(a));
        Arrays.sort(a);
        int l=0,r=a.length-1;

        while(l<r){
            if (a[l]==0&&a[r]!=0){

                int temp=a[l];
                a[l]=a[r];
                a[r]=temp;
                l++;
                r--;

            }else if(a[l]!=0){
                l++;
            }else if(a[r]==0)   {
                r--;
            }

            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < a.length-1; j++) {
                    if (a[j]>a[j+1]){
                        if (a[l]==0||a[r]!=0){
                            continue;
                        }
                            int temp1=a[j];
                            a[j]=a[j+1];
                            a[j+1]=temp1;
                            l++;
                            r--;

                    }
                }
            }
        }
        System.out.println(Arrays.toString(a));
    }
}
