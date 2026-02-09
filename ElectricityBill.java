import java.sql.*;
import java.util.Scanner;

public class ElectricityBill {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:33061/jdbc";
        String user = "root";
        String password = "sumitra1982";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Units Consumed: ");
            int units = sc.nextInt();

            CallableStatement cs =
                    con.prepareCall("{call CalculateBill(?, ?)}");

            cs.setInt(1, id);
            cs.setInt(2, units);
            cs.execute();

            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM Customer WHERE cust_id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n--- Electricity Bill ---");
                System.out.println("Customer ID   : " + rs.getInt("cust_id"));
                System.out.println("Customer Name : " + rs.getString("cust_name"));
                System.out.println("Units Used    : " + rs.getInt("units_consumed"));
                System.out.println("Bill Amount   : ₹" + rs.getDouble("bill_amount"));
            }

            rs.close();
            ps.close();
            cs.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}