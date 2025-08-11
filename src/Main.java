import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // compound interset
        Scanner sc= new Scanner(System.in);

        double principal;
         double rate;
         int timescompounded;
         int years;
         double amount;

         System.out.println("Enter the principal amount");
         principal=sc.nextDouble()/100;
         System .out.println("Enter the interest rate(in%): ");
         rate=sc.nextDouble();
         System .out.println("Enter the # of times compounded per year: ");
         timescompounded=sc.nextInt();
         System.out.println("Enter the years: ");
         years=sc.nextInt();
         amount= principal*Math.pow(1+rate,timescompounded)*years;
         System.out.println("the amount after"+ years+"years is:$"+amount);
         sc.close();
        }
    }
