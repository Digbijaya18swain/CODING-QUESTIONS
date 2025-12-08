
public class Extre04 {
    public static boolean anagrams(String a, String b){
        a= a.replace("\\s","").toLowerCase();
        b=b.replace("\\s","").toLowerCase();

        if(a.length()!=b.length()){
            return false;

        }
        char[] a1 = a.toCharArray();
        char[] b1 = b.toCharArray();
       // Arrays.sort(a1);
        //Arrays.sort(b1);
        for(int i=0;i<=a1.length-1;i++){
            for(int j=0;j<=b1.length-1;i++){
                if(a1[i]==b1[j]){
                    return true;
                }
                else{
                    return false;
                }
            }
        }

        return false;
    }

    public static void main(String arg[]){
        String a="kumar";
        String b="makur";

        if(anagrams(a,b)){
            System.out.println(a+ " and " +b+ " are anagrams ");

        }
        else{
            System.out.println(a+ " and  " +b+" are not anagrams ");

        }

    }
    
}
