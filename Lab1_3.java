import java.util.Scanner;

public class Lab1_3 {
    public static void main(String[] args) {
        System.out.print("Enter 5 numbers: ");
        int[] num = new int[5];
        Scanner Gojo = new Scanner(System.in);

        for (int i=0; i<5; i++) {
            num[i] = Gojo.nextInt();
        }

        Gojo.close();

        int max = num[0];
        int min = num[0];

        for(int j=1; j<num.length; j++) {
            if (num[j] > max) {
                max = num[j];
            }

            if (num[j] < min) {
                min = num[j];
            }
        }

        System.out.println("Among all the five input numbers (" + java.util.Arrays.toString(num) + "), min is " + min + " and max is " + max);
            
    }
}
