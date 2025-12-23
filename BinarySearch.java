package Tek_Pyramid;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
   static Scanner sc= new Scanner(System.in);
    public static void main(String[] args) {
        int[]a={50,60,80,70,50,10,20};
        System.out.println(Arrays.toString(a));
        int key=sc.nextInt();
        if(binary(a,key)){
            System.out.println("present");
        }else{
            System.out.println("not present");
        }
    }
    public static boolean binary(int[]a,int key){
        Arrays.sort(a);
        int l=0,r=a.length-1;

        while(l<=r){

            int m=(l+r)/2;

            if (key==a[m]){
                return true;
            }
            if (key>a[m]){
                l=m+1;
            }
            if (key<a[m]){
                r=m-1;
            }
        }
        return false;
    }
}
