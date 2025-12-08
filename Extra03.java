/*public class Extra03 {
    static String reverse(){
        String str= "my name is khan";
        return new StringBuilder(str).reverse().toString();
    }
    public static void main(String[] args) {
System.out.println(reverse());


    }*/
    public class Extra03 {
        public static String reverseString() {
            String s = "tero fitoor jabse chad gya re";
            StringBuilder reversed= new StringBuilder();
            for(int i=s.length()-1;i>=0;i--){
            reversed.append(s.charAt(i));
            }
            // Your code here
            return reversed.toString();
        }
        public static void main(String arg[]){
          System.out.println(reverseString());
          
        }
    
    
}
