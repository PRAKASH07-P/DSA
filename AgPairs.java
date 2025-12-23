package Tek_Pyramid;

public class AgPairs {
    public static void main(String[] args) {
        String s = "ABCGAG";
        char[] a = s.toCharArray();
        int count = 0;
        int res = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == 'A') {
                count++;
            } else if (a[i] == 'G') {
                res = res + count;
            }
        }
        System.out.println(res);
    }
}
