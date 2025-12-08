

public class DSA05 {
    //FInd min
    public static void main(String arg[]){
        int[] arr={12,21,43,34,2,45,21,65,78,11,22,56,1,3,6};
        int max= max1(arr);
        System.out.println(max);
        int min=min1(arr);
        System.out.println(min);

    }

    static int max1(int[] arr){
        if(arr.length==0){
            return  Integer.MAX_VALUE;
        }
           int max_element=arr[0];
        for(int num: arr){
         
            if(num>max_element){
            max_element=num;
            }
        
        }
     return max_element;


    }

    static int min1(int[] arr){
        if(arr.length==0){
            return Integer.MAX_VALUE;
        }
        int min_element=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min_element){
                min_element=arr[i];
            }
        }
        return min_element;
    }
    
}
