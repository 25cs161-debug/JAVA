package day06;

public class Twodimensionarray {
    public static void main(String[] args) {
        int[][] m = {  {1,2,3},
                    {4,5,6}
                              };
        int[][] n = new int[2][3];
        n[1][2] = 9;
        System.out.println("Rows = "+m.length);
        System.out.println("Column = "+m[0].length);
        System.out.println(m[1][2]);
        System.out.println(n[1][2]);

                            
    }
    
}
