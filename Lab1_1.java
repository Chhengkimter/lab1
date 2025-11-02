import java.util.Scanner;

public class Lab1_1 {
    public static void main(String[] args) {
        Scanner Gojo = new Scanner(System.in);
        int i;
        double sum = 0;
        double average = 0;

        System.out.print("Enter a number: ");
        i = Gojo.nextInt();

        if(i>1000) {
            System.out.println("Invalid input!");
        } else {
            for(int k=1000; k>=i; k--){
                sum = sum + k;
                System.out.println("k =" + k);
            }
        }

        average = sum/(1001-i);
        System.out.println("\n => Total = " + sum);
        System.out.println("\n => Average = " + average);

        Gojo.close();

    }
}
