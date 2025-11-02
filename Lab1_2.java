import java.util.Scanner;

public class Lab1_2 {
    public static void main(String[] args){
        System.out.println("========================================================");
        System.out.println("Welcome to our program");
        System.out.println("'Quadratic Equation Solver ax^2 + bx + c = 0'");
        System.out.println("========================================================");
        
        Scanner num = new Scanner(System.in);
        
        System.out.print("Input a: ");
        double numA = num.nextDouble();
    
        System.out.print("Input b: ");
        double numB = num.nextDouble();
  
        System.out.print("Input c: ");
        double numC = num.nextDouble();

        num.close();

        System.out.println("-------------------------------------------------------");

        double discriminant = numB * numB - 4 * numA * numC;
        double result1 = (-numB + Math.sqrt(discriminant)) / (2 * numA);
        double result2 = (-numB - Math.sqrt(discriminant)) / (2 * numA);


        System.out.print("Roots of this equation: " + numA + "x^2 +" + numB + "x +" + numC + "= 0");
        System.out.printf("X1 = %.4f\n", result1);
        System.out.printf("X2 = %.4f\n", result2);
       
    }       
}
