package day12;
public class Passbyarraypractice {
    static int[] print(int[] arr){
        return arr;
    }
    static int sum(int[] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        return sum;
    }
    static int average(int[] arr){
        int sum=0;
        int average=0;
        int count=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            count++;
        }
        average=sum/count;
        return average;
    }
    static int largest(int[] arr){
        int max = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
    static int smallest(int[] arr){
        int min = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return min;
    }
    static int counteven(int[] arr){
        int even=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even++;
            }
        }
        return even; 
    }
    static int countodd(int[] arr){
        int odd = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2!=0){
                odd++;
            }
        }
        return odd;
    }
    static int countpositive(int[] arr){
        int positive=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                positive++;
            }
        }
        return positive;
    }
    static int countnegative(int[] arr){
        int negative=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                negative++;
            }
        }
        return negative;
    }
    static boolean search(int[] arr, int target){
        boolean found = false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                found=true;
                break;
            }
        }
        return found;
    }
    static int[] reverse(int[] arr){
        int i=0;
        for(int j=arr.length-1;i<j;j--){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
        }
        return arr;
    }
    static int countduplicate(int[] arr){
        int duplicate=0;
        for(int i=0;i<arr.length;i++){
            int element = arr[i];
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(arr[j]==element){
                    count++;
                }
            }
            if(count>1){
                duplicate++;
            }
        }
        return duplicate;
    }
    static int secondlargest(int[] arr){
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        int secondmax = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>secondmax && arr[i]<max){
                secondmax = arr[i];
            }
        }
        return secondmax;
    }
    static boolean sorted(int[] arr){
        int[] temp = arr.clone();
        boolean sorted = false;
        int count=0;
        for(int i=0;i<arr.length;i++){
             for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int t = arr[i];
                    arr[i]=arr[j];
                    arr[j]=t;
                }
             }
        }
        for(int i=0;i<arr.length;i++){
             if(arr[i]==temp[i]){
                count++;
             }
        }
        if(count==arr.length){
            sorted = true;
        }
        return sorted;


    }
    static void frequency(int[] arr){
        boolean arr2[] = new boolean[arr.length];
        for(int i=0;i<arr.length;i++){
            if(arr2[i]){
                continue;
            }
            int element = arr[i];
            int frequency= 1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]==element && arr2[j]==false){
                    frequency++;
                    arr2[j]=true;
                }
            }
            System.out.printf("The frequency of %d is %d",arr[i],frequency);
            System.out.println();
        }
    }
    static int evensum(int[] arr){
        int sum=0;
        for(int i=2;i<arr.length;i+=2){
            sum=sum+arr[i];
        }
        return sum;
    }
    static int[] movezero(int[] arr){
      int pos = 0;
      for(int i=0;i<arr.length;i++){
        if(arr[i]!=0){
            arr[pos]=arr[i];
            pos++;
        }
    }
        while(pos<arr.length){
            arr[pos]=0;
            pos++;
      }
      return arr;
    }
    public static void main(String[] args) {
      int[] answer = print(new int[] {10,20,30});
      for(int nums: answer){
        System.out.print(nums+" ");
      }
      System.out.println();
      System.out.println("The sum of the array is: "+sum(new int[]{10,20,30}));
      System.out.println("The average of the array is: "+average(new int[]{10,20,30}));
      System.out.println("The largest element in the array is: "+largest(new int[]{10,20,30}));
      System.out.println("The smallest element in the array is: "+smallest(new int[]{10,20,30}));
      System.out.println("The even elements in the array is: "+counteven(new int[]{10,20,30,40}));
      System.out.println("The odd elements in the array is: "+countodd(new int[]{10,20,30,40,50}));
      System.out.println("The positive elements in the array is: "+countpositive(new int[]{10,20,-1,-2}));
      System.out.println("The negative elements in the array is: "+countnegative(new int[]{10,20,-2,-4,-6}));
      boolean founded = search(new int[]{10,20,30,40},40);
      if(founded){
        System.out.println("The element is found");
      }
      else{
        System.out.println("The element is not found");
      }
      int[] reverse = reverse(new int[] {10,20,30});
      for(int nums: reverse){
        System.out.print(nums+" ");
      }
      System.out.println();
      System.out.println("The number of duplicate elements are: "+countduplicate(new int[]{10,10,20,20,30,40}));
      System.out.println("The second largest element in the array is: "+secondlargest(new int[] {10,20,30,40}));
      boolean sorted = sorted(new int[] {10,20,30});
      if(sorted){
        System.out.println("The array is sorted");
      }
      else{
        System.out.println("The array is not sorted");
      }
      frequency(new int[]{10,20,30,30,40,50,50});
      System.out.println("The even indexed elements sum is: "+evensum(new int[] {10,20,30,40}));
      int[] result = movezero(new int[] {0,0,1,2,3,0,4,5,6});
      for(int nums: result){
        System.out.print(nums+" ");
      }
    }
    
}
