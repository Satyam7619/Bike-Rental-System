package BikeRentalSystem;

import java.sql.*;

public class BikeRentalService {

    // 🔧 Update these according to your MySQL setup
    private static final String URL = "jdbc:mysql://localhost:3306/bike_db";
    private static final String USER = "root";
    private static final String PASSWORD = "12345"; // <-- change this

    public BikeRentalService() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL Driver
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // -------------------- ADD BIKE --------------------
    public void addBike(Bike bike) {
        String sql = "INSERT INTO bikes (id, model, registration_no, rent_per_hour, available) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bike.getBikeId());
            ps.setString(2, bike.getModel());
            ps.setString(3, bike.getRegistrationNo());
            ps.setDouble(4, bike.getRentPerHour());
            ps.setBoolean(5, true); // newly added b	ike is available

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Bike added successfully to database!");
            } else {
                System.out.println("Failed to add bike.");
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Bike with this ID already exists in database!");
        } catch (SQLException e) {
            System.out.println("Error while adding bike.");
            e.printStackTrace();
        }
    }

    // -------------------- RENT BIKE --------------------
    public void rentBike(int id, int hours) {
        String selectSql = "SELECT rent_per_hour, available FROM bikes WHERE id = ?";
        String updateSql = "UPDATE bikes SET available = FALSE WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement psSelect = conn.prepareStatement(selectSql)) {

            psSelect.setInt(1, id);
            ResultSet rs = psSelect.executeQuery();

            if (!rs.next()) {
                System.out.println("Bike not found in database!");
                return;
            }

            boolean available = rs.getBoolean("available");
            double rentPerHour = rs.getDouble("rent_per_hour");

            if (!available) {
                System.out.println("Bike is already rented!");
                return;
            }

            double amount = hours * rentPerHour;

            try (PreparedStatement psUpdate = conn.prepareStatement(updateSql)) {
                psUpdate.setInt(1, id);
                psUpdate.executeUpdate();
            }

            System.out.println("Bike rented successfully for " + hours + " hour(s).");
            System.out.println("Total amount: Rs." + amount);

        } catch (SQLException e) {
            System.out.println("Error while renting bike.");
            e.printStackTrace();
        }
    }

    // -------------------- RETURN BIKE --------------------
    public void returnBike(int id) {
        String selectSql = "SELECT available FROM bikes WHERE id = ?";
        String updateSql = "UPDATE bikes SET available = TRUE WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement psSelect = conn.prepareStatement(selectSql)) {

            psSelect.setInt(1, id);
            ResultSet rs = psSelect.executeQuery();

            if (!rs.next()) {
                System.out.println("Bike not found in database!");
                return;
            }

            boolean available = rs.getBoolean("available");

            if (available) {
                System.out.println("This bike is not currently rented.");
                return;
            }

            try (PreparedStatement psUpdate = conn.prepareStatement(updateSql)) {
                psUpdate.setInt(1, id);
                psUpdate.executeUpdate();
            }

            System.out.println("Bike returned successfully!");

        } catch (SQLException e) {
            System.out.println("Error while returning bike.");
            e.printStackTrace();
        }
    }

    // -------------------- SEARCH BIKE --------------------
    public void searchBike(int id) {
        String sql = "SELECT * FROM bikes WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Bike b = new Bike(
                        rs.getInt("id"),
                        rs.getString("model"),
                        rs.getString("registration_no"),
                        rs.getDouble("rent_per_hour")
                );
                b.setAvailable(rs.getBoolean("available"));

                System.out.println("Bike Found:");
                System.out.println(b);
            } else {
                System.out.println("Bike not found in database!");
            }

        } catch (SQLException e) {
            System.out.println("Error while searching bike.");
            e.printStackTrace();
        }
    }

    // -------------------- SHOW ALL BIKES --------------------
    public void showAllBikes() {
        String sql = "SELECT * FROM bikes";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean any = false;
            System.out.println("\n---- Bike List (from DB) ----");

            while (rs.next()) {
                any = true;
                Bike b = new Bike(
                        rs.getInt("id"),
                        rs.getString("model"),
                        rs.getString("registration_no"),
                        rs.getDouble("rent_per_hour")
                );
                b.setAvailable(rs.getBoolean("available"));
                System.out.println(b);
            }

            if (!any) {
                System.out.println("No bikes available in the system.");
            }

        } catch (SQLException e) {
            System.out.println("Error while fetching all bikes.");
            e.printStackTrace();
        }
    }

    // -------------------- DELETE BIKE --------------------
    public void deleteBike(int id) {
        String sql = "DELETE FROM bikes WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Bike deleted from database!");
            } else {
                System.out.println("Bike not found in database!");
            }

        } catch (SQLException e) {
            System.out.println("Error while deleting bike.");
            e.printStackTrace();
        }
    }
}
