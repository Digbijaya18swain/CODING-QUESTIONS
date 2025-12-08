public class DSA04 {
    public static void main(String arg[]){
        String s= "Challengers";
        char target='e';
        int ans= search2( s, target,0,4);
        System.out.println(ans);
        }

        static int search2(String s, char target, int start,int end){

            if(s.length()==0){
                System.out.println("not found");
                //return Integer.MAX_VALUE;
            }
            for(int i=start;i<=end;i++){
              
                if(s.charAt(i)==target){
                    return i;
                }
                else{
                    System.out.println("Not found ");
                }
            }
            return Integer.MAX_VALUE ;
        }
    
}
