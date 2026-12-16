package day09;

public class Countingwords {
    public static void main(String[] args) {
        String str = "This is a java programming";
        int words=1;
        for(int i=0;i<str.length();i++){
             char ch = str.charAt(i);
             if(ch==' '){
                words++;
             }
                 
        }
        System.out.println(words);
        
    }
    
}
