public class DSA22{
    public static boolean ispalindrome(String s){
        String cleaned= s.replaceAll("[^a-zA-Z0-9]"," ");
        String reversed = new StringBuilder(cleaned).reverse().toString();
        return cleaned.equalsIgnoreCase(reversed);
    }

    public static void main(String arg[]){
        String s = "racecar";
        System.out.println(ispalindrome(s));

        }
    }





