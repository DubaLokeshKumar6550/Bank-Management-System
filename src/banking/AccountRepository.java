package banking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountRepository {

    public void createAccount(Account acc) {    
        String sql = "INSERT INTO account(name, email, balance) VALUES(?, ?, ?)";

        try (Connection con = DataBase_Connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, acc.getName());
            ps.setString(2, acc.getEmail());
            ps.setDouble(3, acc.getBalance());

            ps.executeUpdate();
            System.out.println("Account Created Successfully.");

        } catch (SQLException e) {
            System.err.println("Error creating account: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Account getAccount(int id) {
        Account acc = null;
        String sql = "SELECT * FROM account WHERE id = ?";

        try (Connection con = DataBase_Connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    acc = new Account();
                    acc.setId(rs.getInt("id"));
                    acc.setName(rs.getString("name"));
                    acc.setEmail(rs.getString("email"));
                    acc.setBalance(rs.getDouble("balance"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error fetching account: " + e.getMessage());
            e.printStackTrace();
        }

        return acc;
    }

    public void updateBalance(int id, double balance) {
        String sql = "UPDATE account SET balance = ? WHERE id = ?";

        try (Connection con = DataBase_Connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, balance);
            ps.setInt(2, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error updating balance: " + e.getMessage());
            e.printStackTrace();
        }
    }
}