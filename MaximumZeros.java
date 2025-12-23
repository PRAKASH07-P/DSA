package Tek_Pyramid;

public class MaximumZeros {

    public static void main(String[] args) {

        String s = "00100101";
        char[] a = s.toCharArray();

        int zeroCount = 0;
        int maxPower = 0;

        for (int i = 0; i < a.length; i++) {

            if (a[i] == '0') {
                zeroCount++;
            }
            else {
                if (zeroCount > maxPower) {
                    maxPower = zeroCount;
                }
            }
        }
        System.out.println(maxPower);
    }
}
