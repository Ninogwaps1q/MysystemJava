
package Main;

import adminDashboard.manageProduct;
import adminDashboard.manageSale;
import adminDashboard.manageUser;
import config.config;
import java.util.Scanner;

public class Main {
    public static Scanner inp = new Scanner(System.in);
    
    public static int loggedInUserId;
    public static String loggedInFullName;
    public static String loggedInRole;
   
    public static void main(String[] args) {
        config con = new config();
        
        System.out.println("\n=========================================");
        System.out.println("PRODUCT SELLING & INVENTORY SYSTEM");
        System.out.println("=========================================");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        
     
        System.out.print("\nChoose an option: ");
        int option = inp.nextInt();
        inp.nextLine();

        switch(option){
            case 1:
                login();
                break;

            case 2:
                register();
                break;

            case 3:
                System.out.println("\nExit.....");
                break;
            
            default: System.out.println("\nInvaled Inputed, Try again.");
                main(null);
                return;
            }
        
    }
    
    public static void register(){
        
        config con  = new config();
        
        System.out.println("\nREGISTER");
        
        System.out.print("Enter Full Name: ");
        String fullName = inp.nextLine();
        
        System.out.print("Create Username: ");
        String uname = inp.nextLine();
        
        System.out.print("Create Password: ");
        String pass = inp.nextLine();
        
        System.out.print("Enter your Email: ");
        String email = inp.nextLine();
        
        System.out.print("Enter contact: ");
        String cont = inp.nextLine();
        
        System.out.print("Choose Role (1. Admin, 2. Cashier)");
        int chooseRole = inp.nextInt();
        
        String role = (chooseRole == 1) ? "Admin" : "Cashier";
                
        System.out.println("\nUser Regiseter Successfully! (Role: " + role +")");
        
        String sql = "INSERT INTO tbl_user(u_name, u_pass, u_fullname, u_email, u_contact, u_role) VALUES (?, ?, ?, ?, ?, ?)";
        con.addRecord(sql, uname, pass, fullName, email, cont, role);
        
    }
    
    
    public static void login(){
        
        config con  = new config();
        
        System.out.println("\nLOGIN");
        
        String sql = "SELECT * FROM tbl_user WHERE  u_name = ? AND u_pass = ?";
        con.addLogin();
    }
    
    public static void adminDashboard() {
        
        manageUser user = new manageUser();
        manageProduct product = new manageProduct();
        manageSale sale = new manageSale();
                
        System.out.println("\n===================");
        System.out.println("=======ADMIN=======");
        System.out.println("===================");
        System.out.println("1. Manage Users");
        System.out.println("2. Manage Product");
        System.out.println("3. Manage Sales");
        System.out.println("4. Inventory Reports");
        System.out.println("5. Logout");
        
        System.out.print("\nChoose an option: ");
        int option = inp.nextInt();
        inp.nextLine();
        
        switch(option){
            
            case 1:
                user.manageUser();
                break;
            
            case 2:
                product.manageProduct();
                break;
            
            case 3:
                sale.manageSale(loggedInUserId, loggedInFullName);
                break;
            
            case 4:
                
                break;
            
            case 5:
                System.out.println("\nLogging out and returning to main menu...\n");
                main(null);
                return;
                
        }
        
        
    }
    
    public static void cashierDashboard(int userId, String fullName) {
        
    } 
}
