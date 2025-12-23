package Tek_Pyramid;

public class a6b12c8 {
    public static void main(String[] args) {
        String s="a6b12c8";
        int i=0;
        while(i<s.length()){
            char ch=s.charAt(i++);
            int num=0;
            while(i<s.length()&&s.charAt(i)>='0'&&s.charAt(i)<='9'){
                num=num*10+(s.charAt(i)-48);
                i++;
            }
            for (int j = 0; j < num; j++) {
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}
