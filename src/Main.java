import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        //1. gathering data from the user and initializing all the variables

        double a;                                   // future value
        System.out.print("Enter the principle amount : ");
        double p = scanner.nextDouble();            // principle ammount
        System.out.print("Enter the annual interest rate : ");
        double r = scanner.nextDouble();            // interest rate
        System.out.print("Enter the number of times the interest is compounded per year : ");
        double n = scanner.nextDouble();            // times the interest is compounded per year
        System.out.print("Enter the time the money is invested or borrowed for, in years : ");
        double t = scanner.nextDouble();            // total time that the money is invested or borrowed for

        //2. using math functions form java lib to get the compound interest

        a = p*Math.pow((1+(r/n)),n*t);

        //3. output

        System.out.printf("Compound interest = %.2f $",a);

        scanner.close();
    }
}