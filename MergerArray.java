package Tek_Pyramid;

import java.util.Arrays;

public class MergerArray {
    public static void main(String[] args) {
        int[]a={1,2,3};
        int[]b={4,5,6,8,9,10};
        int count=0;

        int[]res=new int[a.length+b.length];
//        for (int i = 0,m=0; i < res.length; i++) {
//            if (i<a.length){
//                res[i]=a[i];
//            }else{
//                res[i]=b[m++];
//            }
//        }
//        System.out.println(Arrays.toString(res));
        for (int i = 0; i < a.length; i++) {
            res[count++]=a[i];
        }
        for (int i = 0; i < b.length; i++) {
            res[count++]=b[i];
        }
        System.out.println(Arrays.toString(res));
    }
}
