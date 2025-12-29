package application;

import model.entities.Account;
import model.exceptions.BusinessException;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

            System.out.println("-----------------------------");
            System.out.println("Enter account data");
            System.out.print("Number: ");
            int number = sc.nextInt();
            System.out.print("Holder: ");
            sc.nextLine();
            String holder = sc.nextLine();
            System.out.print("Initial balance: ");
            double balance = sc.nextDouble();
            System.out.print("Withdraw limit: ");
            double withdrawLimit= sc.nextDouble();

            Account acc1 = new Account(number, holder, balance, withdrawLimit);
            System.out.println("----------------------------");
            System.out.print("Enter amount for withdraw: ");
            double amount = sc.nextDouble();
        try{
            acc1.withdrow(amount);
            System.out.printf("New balance: R$ %.2f",acc1.getBalance());;
        }
        catch (BusinessException e){
            System.out.println("Withdraw error: " + e.getMessage());
        }
        sc.close();
    }
}
