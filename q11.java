import java.util.Scanner;

/**
 * Write a description of class q11 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q11
{
    public static void main(String[] args)
     {
         Scanner sc = new Scanner(System.in);
         
         System.out.println("Annual income(NPR)\t Tax Rate\t Tax Payable Calculation");
         System.out.println("Up to 5,00,000\t\t 1%\t\t 1% of income");
         System.out.println("5,00,001 to 7,00,000\t 10%\t\t 5,000+10% of income above 5,00,000");
         System.out.println("7,00,001 to 10,00,000\t 20%\t\t 15,000+20% of income above 7,00,000");
         System.out.println("10,00,001 to 20,00,000\t 30%\t\t 35,000+30% of income above 10,00,000");
         System.out.println("20,00,001 to 50,00,000\t 36%\t\t 3,35,000+36% of income above 20,00,000");
         System.out.println("Above 50,00,000\t\t 39%\t\t 11,35,000+39% of income above 50,00,000");
         
          System.out.println("Enter your Annual income in NPR");
          int income = sc.nextInt();
          double tax = 0;
             if (income <= 500000) 
             {
            tax = income * 0.01;
            System.out.println("Your annual income tax is"+tax);
            }
        else if (income <= 700000) 
        {
            tax = 5000 + (income - 500000) * 0.10;
            System.out.println("Your annual income tax is" +tax);
        } 
        else if (income <= 1000000) 
        {
            tax = 25000 + (income - 700000) * 0.20;
            System.out.println("Your annual income tax is" +tax);
        } 
        else if (income <= 2000000)
        {
            tax = 85000 + (income - 1000000) * 0.30;
            System.out.println("Your annual income tax is" +tax);
        } 
        else if (income <= 5000000) 
        {
            tax = 385000 + (income - 2000000) * 0.36;
            System.out.println("Your annual income tax is" +tax);
        } 
        else 
        {
            tax = 1495000 + (income - 5000000) * 0.39;
            System.out.println("Your annual income tax is" +tax);
        }

        }
}