
import java.util.Arrays;
//WAP to return first and last position of a number in an array 
public class DSA13 {
    public static void main(String arg[]){
        int[] arr = {1,2,3,4,1,3,6,7,8,7,4,3,2};
       // Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int target=3;
        int[] result = flindex(arr,target);
        System.out.println(Arrays.toString(result));
    }
    static int[] flindex(int[] arr,int target){
        int first=Integer.MIN_VALUE;
        int last = Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                first=i;
                break;
            }

        }
         if(first==-1){
            return new int[]{-1,-1};
        }

        for(int j=arr.length-1;j>=0;j--){
            if(arr[j]==target){
                last=j;
                break;
            }
        }
       
        return new int[]{first,last};
        
    }
    
}
