package Tek_Pyramid;

import java.util.Arrays;

public class OccuranceOfWords {
    public static void main(String[] args) {
        String s = "Java is great and Java is powerful";
//        String ans="";
        String[]a=s.split(" ");
        System.out.println(Arrays.toString(a));
        int count=1;
        for (int i = 0; i < a.length; i++) {
            count=1;
            if (a[i].equalsIgnoreCase(" ")){
                continue;
            }
            for (int j = i+1; j < a.length; j++) {
                if (a[i].equalsIgnoreCase(a[j])){
                    count++;
                    a[j]=" ";
                }
            }
            System.out.println(a[i]+":"+count);
        }
    }
}
