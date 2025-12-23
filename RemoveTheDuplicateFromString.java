package Tek_Pyramid;

import java.util.Arrays;

public class RemoveTheDuplicateFromString {
    public static void main(String[] args) {
        String s = "Java is great and Java is powerful";
        String[] a = s.split(" ");

        System.out.println(Arrays.toString(a));
        String ans = "";

        boolean flag = false;
        for (int i = 0; i < a.length; i++) {
            flag = false;
            for (int j = 0; j < i; j++) {
                if (a[i].equals(a[j])) {
                    flag = true;
                    break;
                }
            }
            if (!flag) {
                ans += a[i] + " ";
            }
        }

        System.out.println(ans);
    }
}
