public class DSA03 {
    public static void main(String arg[]){
        String s= "Digbijaya";
        char target='b';
        System.out.println(search(s,target));

         



    }
    static char search(String str,char target){
        if(str.length()==0){
            System.out.println("Error");
            
        }
        for(char ch: str.toCharArray()){
            if(ch== target){
                return ch;
            }
            


        }
        return target;
        
    }
    
}
