    package Tek_Pyramid;

    public class Demo {
        public static void main(String[] args) {

            int n = 100;
            int pm = 0;

            for (int i =1; i <=n; i++) {
                int count = 0;

                for (int j = 1; j * j <= i; j++) {
                    if (i % j == 0) {
                        if (i / j == j) {
                            count++;
                        } else {
                            count += 2;
                        }
                    }
                }
                if (count == 2) {
                    pm++;
                }
            }
            System.out.println(pm);
        }
    }
