package Tek_Pyramid;

import java.util.Arrays;

public class FlattenListRemoveDup {
    public static void main(String[] args) {
        int[][]a={
                {1,2,3},
                {2,3,4,},
                {4,5}
        };

        int[]temp=new int[20];
        int size=0;

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                int current=a[i][j];
                boolean isDuplicate=false;

                for (int k = 0; k < size; k++) {
                    if (temp[k]==current){
                        isDuplicate=true;
                        break;
                    }
                }
                if (!isDuplicate) {
                    temp[size++] = current;
                }
            }
        }
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size-1; j++) {
                if (temp[j]>temp[j+1]){
                    int temp1=temp[j];
                    temp[j]=temp[j+1];
                    temp[j+1]=temp1;
                }
            }
        }

        int result[] = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = temp[i];
        }

        System.out.println(Arrays.toString(result));
    }
}
