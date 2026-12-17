package day09;

public class Frequencyofcharacter {
    public static void main(String[] args) {
         String str = "This is java programming";

        String sh = "";
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch!=' '){
                sh+=ch;
            }
        }
        sh=sh.toLowerCase();
        char[] a = sh.toCharArray();
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                if(a[i]>a[j]){
                    char temp = a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }
        int i=0;
        while(i<a.length){
            int j=i+1;
            int count=1;

            while(j<a.length && a[i]==a[j]){
                count++;
                j++;
            }
            System.out.println(a[i]+" "+count);
            i=j;
        } 

        //another method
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
              if(count>0){
              System.out.print(ch+" "+count+" ");
              }
        }

        
   
    }
}
