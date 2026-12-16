package day09;

public class Findingduplicateinstring {
    public static void main(String[] args) {
         String newstring = "This is a java program";
        newstring = newstring.toLowerCase();
        for(char ch = 'a';ch<='z';ch++){
              int count=0;
              for(int k=0;k<newstring.length();k++){
                 char letter = newstring.charAt(k);
                  if(ch==letter && ch!=' ' ){
                    count++;
                  }
              }
              if(count>1){
              System.out.println(ch);
              }
        }
    }
    
}