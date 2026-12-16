package day09;

public class Stringremovespace {
    public static void main(String[] args) {
        String a = " s id dd harth ";
        String b = "";
        for(int i=0;i<a.length();i++){
            char ch = a.charAt(i);
            if(ch!=' '){
                b+=ch;
               
            }
        }
        System.out.print(b);
    }
    
}
