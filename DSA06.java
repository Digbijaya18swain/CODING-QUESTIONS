import java.util.*;
//print 2D array and search in it and find max element
public class DSA06 {
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        
        int[][] arr={
{12,23,45,67},
{11,22,33,44},
{51,31,71,81},
{98,76,65,54}

        };
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                System.out.print(arr[row][col]+ "  ");
            }
            System.out.println();

        }
        //System.out.println(Arrays.deepToString(arr));
        System.out.println("Enter the number you want to search in 2D array");
        int target=sc.nextInt();

        
        int[] ans= search2D(arr,target);
        System.out.println(Arrays.toString(ans)); 

        int[] ans2= max2D(arr);
        System.out.println(Arrays.toString(ans2));
    } 

    static int[] search2D(int[][] arr, int target){
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                if(arr[row][col]==target){
                    return new int[]{row,col};
                }

            }
        }
        return new int[]{-1,-1};
    }
        

    
    static int[] max2D(int[][] arr){
        int max_element= Integer.MIN_VALUE;
        int[] max_position= new int[2];
        for(int row=0;row<arr.length;row++){
            for(int col=0;col<arr[row].length;col++){
                if(arr[row][col]>max_element){
                    max_element=arr[row][col];
                     max_position[0]= row;
                     max_position[1]=col;   
                }
               // return new int[]{max_element,max_position[0],max_position[1]};

            }
        }
        return new int[] {max_element,max_position[0],max_position[1]};

    }
    
}
