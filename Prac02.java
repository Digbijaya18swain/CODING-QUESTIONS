import java.util.*;
//WAP TO ADD MULTIPLE NUMBERS
public class Prac02 {
    public static void main(String[] args) {
       /*  Scanner sc = new Scanner(System.in);
        int sum = 0;
        int number;

        System.out.println("Enter numbers to add (enter 0 to finish):");

        while (true) {
            number = sc.nextInt();
            if (number == 0) {
                break; // Exit the loop if the user enters 0
            }
            sum += number; // Add the entered number to the sum
        }

        System.out.println("The final sum is: " + sum);*/

        Scanner sc = new Scanner(System.in);

        int sum=0;
        int num;

        System.out.println("Enter numbers to add");

        while(true){
            num= sc.nextInt();
            if(num==0){
                break;
                

            }
            sum+=num;
        }
        System.out.println("The final number is" +sum);

    }
}
