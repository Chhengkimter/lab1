import java.util.Scanner;

public class Lab1_5 {
    public static void main(String[] args) {
        Scanner Gojo = new Scanner(System.in);
        System.out.print("Enter a number bigger than 2: ");
        int num = Gojo.nextInt();
        Gojo.close();

        System.out.print("All prime numbers from 2 to " + num + ": ");

        for (int j=2; j<=num; j++) {
            boolean prime = true;

            for(int i=2; i<j; i++)
            if (j % i == 0){
                prime = false;
            } 

            if (prime) {
                System.out.print(j + " ");
            }
        }   
    }
}