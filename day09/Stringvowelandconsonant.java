package day09;

public class Stringvowelandconsonant {
    public static void main(String[] args) {
        String st = "This is a java programming";
        String s = st.toLowerCase();
        int vowel=0;
        int consonant=0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                  vowel++;
            }
            else if(ch==' '){
                continue;
            }
            else{
                consonant++;
            }
        }
        System.out.println(vowel);
        System.out.println(consonant);
    }
    
}
