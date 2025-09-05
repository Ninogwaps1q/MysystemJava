
package adminDashboard;

import config.config;
import java.util.Scanner;
import  Main.Main;


public class manageUser {
    
    public void manageUser(){
        String resp;
        
        do{
            System.out.println("\n=====================");
            System.out.println("=====MANAGE USER=====");
            System.out.println("=====================");
            System.out.println("1. Add User");
            System.out.println("2. View User");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. back");

            System.out.print("\nChoose an option: ");
            int option = Main.inp.nextInt();
            Main.inp.nextLine();
            
            boolean x = true;

            switch(option){

                case 1:
                    addUser();
                    break;

                case 2:
                    viewUser();
                    break;

                case 3:
                    updateUser();
                    break;
                
                case 4:
                    deleteUser();
                    break;
                
                case 5:
                    Main.adminDashboard();
                   return;
                   
                default: System.out.println("\nInvald inputed, Try again");
                    x = false;
                    break;
            }
            if(x){
                System.out.print("Do you want to continue in the Manage User (yes/no): ");
                resp = Main.inp.nextLine();
            }else{
                resp = "yes";
            }
        }while(resp.equals("yes") || resp.equals("1"));
    }
    
    public void addUser(){
        
        Scanner inp = new Scanner(System.in);
        config con = new config();
        
        System.out.println("\nREGISTER");
        
        System.out.print("Enter Full Name: ");
        String fullName = Main.inp.nextLine();
        
        System.out.print("Create Username: ");
        String uname = Main.inp.nextLine();
        
        System.out.print("Create Password: ");
        String pass = Main.inp.nextLine();
        
        System.out.print("Enter your Email: ");
        String email = Main.inp.nextLine();
        
        System.out.print("Enter contact: ");
        String cont = Main.inp.nextLine();
        
        System.out.print("Choose Role (1. Admin, 2. Cashier)");
        int chooseRole = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String role = (chooseRole == 1) ? "Admin" : "Cashier";
                
        System.out.println("\nUser Regiseter Successfully! (Role: " + role +")");
        
        String sql = "INSERT INTO tbl_user(u_name, u_pass, u_fullname, u_email, u_contact, u_role) VALUES (?, ?, ?, ?, ?, ?)";
        con.addRecord(sql, uname, pass, fullName, email, cont, role);
    }
    
    public void viewUser(){
        
        config con = new config();
        
        String productManagement = "SELECT * FROM tbl_user";
        String[] productManagementHeaders = {"User Id", "Full Name", "Username", "Password", "Email", "Contact", "Role"};
        String[] productManagementColumns = {"u_id", "u_fullname", "u_name", "u_pass", "u_email", "u_contact", "u_role"};
        
        con.viewRecords(productManagement, productManagementHeaders, productManagementColumns);
    }
    
    public void updateUser(){
        
        config con = new config();
        
        System.out.println("Enter User Id to Update: ");
        int userIdUpdate = Main.inp.nextInt();
        
        System.out.println("Select the field you want to update!");
        System.out.println("1. Full Name");
        System.out.println("2. Username");
        System.out.println("3. Password");
        System.out.println("4. Email");
        System.out.println("5. Contact");
        System.out.println("6. Role");
        System.out.println("7. All");
        System.out.println("8. Back");
        
        System.out.print("\nChoose an option: ");
        int option = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String column = "";
        switch(option){
            
            case 1: column = "u_fullname"; break;
            case 2: column = "u_name"; break;
            case 3: column = "u_pass"; break;
            case 4: column = "u_email"; break;
            case 5: column = "u_contact"; break;
            case 6: column = "u_role"; break;
            
        }
        if(!column.isEmpty()){
            System.out.print("Enter New Value " +column+ " to Updare" );
            String newValue = Main.inp.nextLine();
            
            String sqlUpdate = "UPDATE tbl_user SET " +column+ " = ? WHERE u_id = ?";
            con.updateRecord(sqlUpdate, newValue, userIdUpdate);
        }else if(option == 7){
            System.out.print("Enter new Full Name: ");
            String newFullName = Main.inp.nextLine();
            
            System.out.print("Enter new Username: ");
            String newUname = Main.inp.nextLine();
            
            System.out.print("Enter new Password: ");
            String newPass = Main.inp.nextLine();
            
            System.out.print("Enter new Email: ");
            String newEmail = Main.inp.nextLine();
            
            System.out.print("Enter new Contact: ");
            String newContact = Main.inp.nextLine();
            
            System.out.print("Enter new Role: ");
            String newRole = Main.inp.nextLine();
            
            String sqlUpdate = "UPDATE tbl_user SET u_fullname = ?, u_name = ?, u_pass = ?, u_email = ?, u_contact = ?, u_role = ? WHERE u_id = ?";
            con.updateRecord(sqlUpdate, newFullName, newUname, newPass, newEmail, newContact, newRole, userIdUpdate);
        }
    }
    
    public void deleteUser(){
        
        System.out.println("Enter User Id to delete: ");
        int userIdDelete = Main.inp.nextInt();
        
        config con = new config();
        String sqlDelete = "DELETE FROM tbl_user WHERE u_id = ?";
        con.deleteRecord(sqlDelete, userIdDelete);
    }
}
