class DSA02{
    public static void main(String arg[]){
        int[] num={12,23,34,45,56,67,78,89,90};
        int target=56;

        int ans= linearsearch(num,target);
        System.out.println(ans);


    }

    static int linearsearch(int[] num, int target){

        if( num.length==0){
            System.out.println("Error");
            return -1;
        }

         
            for(int i=0;i<num.length;i++){
                int element=num[i];
                if(element==target){
                    System.out.println("found it");
                    return element;
                    

                
            }
             
        }
            return -1;
        
           

    }
}