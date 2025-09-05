package adminDashboard;

import Main.Main;
import config.config;
import static config.config.connectDB;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class manageSale {

    public void manageSale(int cashierId, String cashierName) {
        boolean run = true;
        while (run) {
            System.out.println("\n=====================");
            System.out.println("=====MANAGE SALES=====");
            System.out.println("=====================");
            System.out.println("1. Create Sale");
            System.out.println("2. View Sale");
            System.out.println("3. Update Sale");
            System.out.println("4. Delete Sale");
            System.out.println("5. Back");

            System.out.print("\nChoose an option: ");
            int option = Main.inp.nextInt();
            Main.inp.nextLine();

            switch (option) {
                case 1:
                    createSale(cashierId, cashierName);
                    break;
                case 5:
                    run = false; // exit loop to go back
                    break;
                default:
                    System.out.println("Option not implemented yet!");
            }
        }
    }

    public void createSale(int cashierId, String cashierName) {

        config con = new config();
        LocalDateTime now = LocalDateTime.now();
        String saleDate = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        System.out.println("\nCREATE NEW SALE");
        System.out.println("Cashier: " + cashierName + " (UserID: " + cashierId + ")");
        System.out.println("Date: " + saleDate);

        float totalAmount = 0; // total amount for this sale
        boolean addMore = true;

        // -------------------------------
        // 1. Get current cumulative total of this user
        // -------------------------------
        double prevTotal = 0;
        String sqlPrevTotal = "SELECT SUM(s_total) AS totalSales FROM tbl_sale WHERE u_id = ?";
        try (Connection conn = connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sqlPrevTotal)) {

            pstmt.setInt(1, cashierId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                prevTotal = rs.getDouble("totalSales"); // sum of all previous sales
            }
        } catch (Exception e) {
            System.out.println("Error calculating previous total: " + e.getMessage());
        }

        // -------------------------------
        // 2. Insert a new sale using the current total instead of 0
        // -------------------------------
        String sqlInsert = "INSERT INTO tbl_sale(u_id, s_date, s_total) VALUES(?, ?, ?)";
        con.addRecord(sqlInsert, cashierId, saleDate, prevTotal);

        // -------------------------------
        // 3. Get the last inserted sale ID
        // -------------------------------
        int saleId = 0;
        try (Connection conn = connectDB();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT last_insert_rowid() AS lastId")) {
            if (rs.next()) {
                saleId = rs.getInt("lastId");
            }
        } catch (Exception e) {
            System.out.println("Error getting last sale ID: " + e.getMessage());
            return;
        }

        // -------------------------------
        // 4. Loop to add products to the sale
        // -------------------------------
        while (addMore) {
            System.out.print("\nEnter Product Id to Sale: ");
            int pIdSale = Main.inp.nextInt();

            System.out.print("Enter Quantity: ");
            int quan = Main.inp.nextInt();
            Main.inp.nextLine(); // consume newline

            // 4a. Check product stock
            double[] productInfo = con.checkProductStock(pIdSale, quan);
            if (productInfo == null) continue; // if stock not enough, skip

            double price = productInfo[0];
            double subtotal = price * quan;
            totalAmount += subtotal; // add to total sale

            // 4b. Insert sale details
            String sqlDetail = "INSERT INTO tbl_saledetails(s_id, p_id, sd_quantity, sd_price, sd_total, s_date) VALUES(?, ?, ?, ?, ?, ?)";
            con.addRecord(sqlDetail, saleId, pIdSale, quan, price, subtotal, saleDate);

            // 4c. Update product stock in tbl_product
            int remainingStock = (int) productInfo[1] - quan;
            String sqlUpdateStock = "UPDATE tbl_product SET p_stockquantity = ? WHERE p_id = ?";
            con.updateRecord(sqlUpdateStock, remainingStock, pIdSale);

            System.out.println("Added: " + quan + " x ProductID " + pIdSale + " = " + subtotal);
            System.out.println("Remaining Stock: " + remainingStock);

            System.out.print("Continue adding products? (yes/no): ");
            String resp = Main.inp.nextLine();
            if (!resp.equalsIgnoreCase("yes")) {
                addMore = false;
            }
        }

        // -------------------------------
        // 5. Update total amount in tbl_sale
        // Add the current sale total to previous cumulative total
        // -------------------------------
        String sqlUpdateSaleTotal = "UPDATE tbl_sale SET s_total = ? WHERE s_id = ?";
        con.updateRecord(sqlUpdateSaleTotal, prevTotal + totalAmount, saleId);

        // -------------------------------
        // 6. Print receipt
        // -------------------------------
        System.out.println("\n========== RECEIPT ==========");
        System.out.println("Sale ID: " + saleId);
        System.out.println("Cashier: " + cashierName);
        System.out.println("Date: " + saleDate);
        System.out.println("Total Amount (this sale): " + totalAmount);
        System.out.println("Total Amount (cumulative): " + (prevTotal + totalAmount));
        System.out.println("=============================");

        // -------------------------------
        // 7. Show total cumulative sales of this user
        // -------------------------------
        showTotalSalesByUser(cashierId);

        System.out.print("Do you want to create another sale? (yes/no): ");
        String another = Main.inp.nextLine();
        if (another.equalsIgnoreCase("yes")) {
            createSale(cashierId, cashierName);
        } else {
            System.out.println("Returning to Manage Sales menu...");
        }
    }

    // Method to show total sales of a user
    public void showTotalSalesByUser(int userId) {
        config con = new config();
        String sql = "SELECT SUM(s_total) AS totalSales FROM tbl_sale WHERE u_id = ?";
        try (Connection conn = connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            if(rs.next()){
                double totalSales = rs.getDouble("totalSales");
                System.out.println("Cumulative total sales of User ID " + userId + ": " + totalSales);
            } else {
                System.out.println("No sales found for this user.");
            }
        } catch(Exception e) {
            System.out.println("Error retrieving total sales: " + e.getMessage());
        }
    }
}
