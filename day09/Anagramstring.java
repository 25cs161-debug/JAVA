package day09;

public class Anagramstring {
    public static void main(String[] args) {
        String s1 = "abb";
        String s2 = "abb";
        int count=0;
        if(s1.length()==s2.length()){
            boolean[] character = new boolean[s2.length()];
            for(int i=0;i<s1.length();i++){
                char ch=s1.charAt(i);
                for(int j=0;j<s2.length();j++){
                    if(ch==s2.charAt(j) && !character[j]){
                         count++;
                         character[j]=true;
                         break;
                    }
                }
            }
             if(count==s1.length() && count==s2.length()){
            System.out.print("Anagram");
        }
        else{
            System.out.print("Not Anagram");
        }
            
        }

        else{
            System.out.print("Not Anagram");
        }
        
        
    }
    
}
