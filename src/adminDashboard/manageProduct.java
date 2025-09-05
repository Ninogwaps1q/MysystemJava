
package adminDashboard;

import Main.Main;
import config.config;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class manageProduct {
    
    public void manageProduct(){
        String resp;
        
        do{
            System.out.println("\n========================");
            System.out.println("=====MANAGE PRODUCT=====");
            System.out.println("========================"); 
            System.out.println("1. Add Product");
            System.out.println("2. View Product");
            System.out.println("3. Update Product");
            System.out.println("4. Update Product");
            System.out.println("5. Back");

            System.out.print("\nChoose an option: ");
            int option = Main.inp.nextInt();
            Main.inp.nextLine();

            boolean x = true;

            switch(option){

                case 1:
                    addProduct();
                    break;

                case 2:
                    viewProduct();
                    break;

                case 3:
                    updateProduct();
                    break;

                case 4:
                    deleteProduct();
                    break;

                case 5:
                    Main.adminDashboard();
                    return;
                    
                default: System.out.println("\nInvaled inputed, Try again");
                    x = false;
                    break;
            }
            
            if(x){
                System.out.println("Do you want to continue in the Manage Product (yes/no): ");
                resp = Main.inp.nextLine();
            }else{
                resp = "yes";
            }
        }while(resp.equals("yes") || resp.equals("1"));
        
    }
    
    public void addProduct(){
        
        config con = new config();
        
        System.out.print("\nEnter Product Name: ");
        String pName = Main.inp.nextLine();
        
        System.out.print("Product Cateory: ");
        String category = Main.inp.nextLine();
        
        System.out.print("Product Price: ");
        float price = Main.inp.nextFloat();
        
        System.out.print("Stock Quantity: ");
        int stock = Main.inp.nextInt();
        Main.inp.nextLine();
        
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String pAddDate = currentDate.format(formatter);
           
        System.out.println("Product Added Successfully!");
        System.out.println("→ Stock added on: " + pAddDate);
        
        String sql = "INSERT INTO tbl_product (p_name, p_category, p_price, p_stockquantity, p_date) VALUES(?, ?, ?, ?, ?)";
        con.addRecord(sql, pName, category, price, stock, pAddDate);
        
    }
    
    public void viewProduct(){
        
        config con = new config();
        
        String productManagement = "SELECT * FROM tbl_product";
        String[] productHeaders = {"Product Id", "Product Name", "Category", "Price","Stock", "Date"};
        String[] productColumns = {"p_id", "p_name", "p_category", "p_price", "p_stockquantity", "p_date"};
        
        con.viewRecords(productManagement, productHeaders, productColumns);
        
    }
    
    public void updateProduct(){
        
        System.out.println("\nEnter Product Id to Update: ");
        int pIdUpdate = Main.inp.nextInt();
        Main.inp.nextLine();
        
        System.out.print("\nEnter new Product Name: ");
        String newPname = Main.inp.nextLine();
        
        System.out.print("Enter new Product category: ");
        String newCategory = Main.inp.nextLine();
        
        System.out.print("Enter new Product Price: ");
        float newPrice = Main.inp.nextFloat();
        
        System.out.print("Enter new Product stock: ");
        int newStock = Main.inp.nextInt();
        Main.inp.nextLine();
        
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String newDate = currentDate.format(formatter);
        
        config con = new config();
        String sqlUpdate = "UPDATE tbl_product SET p_name = ?, p_category = ?, p_price = ?, p_stockquantity = ?, p_date = ? WHERE p_id = ?";
        con.updateRecord(sqlUpdate, newPname, newCategory, newPrice, newStock, newDate, pIdUpdate);
    }
    
    public void deleteProduct(){
        
        System.out.print("\nEnter product Id to delete: ");
        int pIdDelete = Main.inp.nextInt();
        
        config con = new config();
        String sqlDelete = "DELETE FROM tbl_product WHERE p_id = ?";
        con.deleteRecord(sqlDelete, pIdDelete);
            
    }
}
