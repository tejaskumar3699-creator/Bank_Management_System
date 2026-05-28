package Operations;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import Entity.AccDetails;

public class Oprtns {

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml")
           .addAnnotatedClass(AccDetails.class);

        org.hibernate.SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        while (true) {
            System.out.println("**** BANK MENU ******");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Delete Account");
            System.out.println("6. View Balance");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 1) {
                Transaction tx = session.beginTransaction();

                AccDetails ac = new AccDetails();

                System.out.print("Enter account Number: ");
                ac.setAcc_No(scanner.nextInt());
                scanner.nextLine();

                System.out.print("Enter Name: ");
                ac.setName(scanner.nextLine());

                System.out.print("Enter Balance amount: ");
                ac.setBalance(scanner.nextDouble());
                scanner.nextLine();

                System.out.print("Enter Branch: ");
                ac.setBranch(scanner.nextLine());

                session.save(ac);
                tx.commit();

                System.out.println("✅ Account created Successfully");

            } 
            
            //View Accounts
            else if (choice == 2) {
                Query<AccDetails> query = session.createQuery("FROM AccDetails", AccDetails.class);
                List<AccDetails> list = query.list();

                for (AccDetails ac : list) {
                    System.out.println("--------------------------------");
                    System.out.println("Account Number : " + ac.getAcc_No());
                    System.out.println("Customer Name           : " + ac.getName());
                    System.out.println("Balance        : " + ac.getBalance());
                    System.out.println("Branch         : " + ac.getBranch());
                }

            } 
            
            //Deposit Amount
            else if (choice == 3) {
                Transaction tx = session.beginTransaction();

                System.out.print("Enter account Number: ");
                int Acc_No = scanner.nextInt();
                
                AccDetails ac = session.get(AccDetails.class, Acc_No);
                System.out.println("Balance Amount :"+ac.getBalance());
                
                if (ac != null) {
                    System.out.print("Enter Amount to deposit: ");
                    double amount = scanner.nextDouble();

                    ac.setBalance(ac.getBalance() + amount);
                    session.update(ac);
                    tx.commit();

                    System.out.println("✅ Deposited successfully");
                    System.out.println("Balance Amount :"+ac.getBalance());
                } else {
                    System.out.println("Account not found");
                    tx.rollback();
                }

            } 
            
            //Withdraw Amount
            else if (choice == 4) {
                Transaction tx = session.beginTransaction();

                System.out.print("Enter account Number: ");
                int Acc_No = scanner.nextInt();

                AccDetails ac = session.get(AccDetails.class, Acc_No);

                if (ac != null) {
                    System.out.print("Enter Amount to withdraw: ");
                    double amount = scanner.nextDouble();

                    if (amount <= ac.getBalance()) {
                        ac.setBalance(ac.getBalance() - amount);
                        session.update(ac);
                        tx.commit();

                        System.out.println("✅ Withdraw successful");
                        System.out.println("Remaining Balance: " + ac.getBalance());
                    } else {
                        System.out.println(" Insufficient Balance");
                        tx.rollback();
                    }
                } else {
                    System.out.println(" Account not found");
                    tx.rollback();
                }

            } 
            //Delete operation
            else if (choice == 5) {
                Transaction tx = session.beginTransaction();
                System.out.println("Enter UserName");
                String username=scanner.nextLine();
                System.out.println("Enter password :");
                String passwordString=scanner.nextLine();
                System.out.print("Enter Account Number: ");
                int Acc_No = scanner.nextInt();

                AccDetails ad = session.get(AccDetails.class, Acc_No);

                if (ad != null) {
                    session.delete(ad);
                    tx.commit();
                    System.out.println("✅ Account Deleted successfully");
                } else {
                    System.out.println("Account not found");
                    tx.rollback();
                }

            }

            else if(choice==6) {
            	 System.out.println("Enter Account Number");
            	 int accNo=scanner.nextInt();
            	 AccDetails ac= session.get(AccDetails.class, accNo);
            	 
            	 
            	 
            	 
            	 System.out.println("Balance :"+ac.getBalance());
            }
            //Exit
            else if (choice == 7) {
                System.out.println("🙏 Thank You! Visit Again 👍👍👍");
                break;
            } else {
                System.out.println(" Invalid choice. Please choose from the menu.");
            }
        }
        
        

        session.close();
        factory.close();
        scanner.close();
    }
}