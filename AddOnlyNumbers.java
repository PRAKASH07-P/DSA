package Tek_Pyramid;

public class AddOnlyNumbers {
    public static void main(String[] args) {
        String s="a6b12c8";
        System.out.println(s);
        char[]a=s.toCharArray();
        int sum=0;
        String temp="";
        for (int i = 0; i < a.length; i++) {
            char ch=s.charAt(i);
            if (ch>='0'&&ch<='9'){
                temp+=ch;
            }else if(!temp.equals("")){
                sum+=Integer.parseInt(temp);
                temp="";
            }
        }
        if (!temp.equals("")){
            sum+=Integer.parseInt(temp);
        }
        System.out.println(sum);
    }
}
