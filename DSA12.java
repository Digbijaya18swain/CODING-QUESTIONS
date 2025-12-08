import java.util.*;
//Ceiling value of a character
class DSA12 {
    public static void main(String arg[]) {
        char[] ch = {'e', 'a', 'r', 'p', 'w', 'c', 'j'};
        Arrays.sort(ch);
        System.out.println(Arrays.toString(ch));
        char target = 'b'; // Target character
        char ans = findchar(ch, target);
        System.out.println(ans);
    }

    static char findchar(char[] ch, char target) {
        int start = 0;
        int end = ch.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target > ch[mid]) {
                start = mid + 1;
            } else if (target < ch[mid]) {
                end = mid - 1; 
            } else {
                return ch[mid]; // Target found
            }
        }

        // If target is greater than all elements, wrap around and return first element
        if (start >= ch.length) {
            return ch[0];
        }

        // Otherwise, return the ceiling character
        return ch[start];
    }
}
