package day08;

public class Maxconsecutivenum {
    public static void main(String[] args) {
        int[] a = {1,2,1,1,3,3,3,1,1,1,1,1,4,4,4,4,4,4};
        int newcount=0;
        int index=0;
        for(int i=0;i<a.length;i++){
              int count = 1;
              for(int j=i+1;j<a.length;j++){
                if(a[i]==a[j]){
                    count++;
                }
                else{
                    break;
                }
              }
              if(count>newcount){
                   newcount=count;
                   index=i;
              }
              
        }
        System.out.print(a[index]+" "+newcount);
    }
    
}
