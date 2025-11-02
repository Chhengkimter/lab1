import java.util.Scanner;

public class Lab1_4 {
    public static void main(String[] args) {
     
            Scanner Gojo = new Scanner(System.in);
            
            boolean valid = false;

            while(!valid){
                System.out.print("Please enter the data YYYY-MM_DD :");

                String date = Gojo.nextLine();

            try {
                String[] parts = date.split("-");
                int year = Integer.parseInt(parts[0]);
                int month = Integer.parseInt(parts[1]);
                int day = Integer.parseInt(parts[2]);
                valid = true;

                if (year < 1 || month < 1 || month > 12) {
                    System.out.println("Invalid");
                    valid = false;
                    continue;
                } else {
                    switch(month){
                        case 1,3,5,7,8,10,12: 
                            if (day <=0 || day > 31) {
                                System.out.println("Invalid");
                                valid = false;
                                break;
                            }
                        case 2:
                            if (day <= 0 || day >= 29) {
                                System.out.println("Invalid");
                                valid = false;
                                break;
                            }
                        case 4,6,9,11:
                            if (day <=0 || day > 30) {
                                System.out.println("Invalid");
                                valid = false;
                                break;
                            }
                    }
                }

                if (valid) {
                    System.out.println("Valid");
                    valid = false; // to always continue the loop even if its valid
                }

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Make sure the format is YYYY-MM_DD");
                
            } catch (Exception e) {
                System.out.println("Only number is allowed.");
            }
            }
                
            Gojo.close();
    }
}
