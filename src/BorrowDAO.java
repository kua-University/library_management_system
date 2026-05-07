import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BorrowDAO {

    private Connection connect() throws Exception {
        String url = "jdbc:postgresql://localhost:5432/library_db";
        String user = "postgres";
        String password = "2853";
        return DriverManager.getConnection(url, user, password);
    }

    // ================= BORROW BOOK (ONLY BY IDs) =================
    public void borrowBook(int memberId, int bookId) {

        String sql = "INSERT INTO borrow(member_id, book_id, status) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, memberId);
            ps.setInt(2, bookId);
            ps.setString(3, "BORROWED");

            ps.executeUpdate();

            System.out.println("✔ Book borrowed successfully!");

        } catch (Exception e) {
            System.out.println("❌ Borrow failed: " + e.getMessage());
        }
    }

    // ================= VIEW BORROWED =================
    public List<String> getBorrowed() {

        List<String> list = new ArrayList<>();

        String sql = "SELECT * FROM borrow ORDER BY id";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(
                    rs.getInt("id") + " | " +
                    rs.getInt("member_id") + " | " +
                    rs.getInt("book_id") + " | " +
                    rs.getString("status")
                );
            }

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }

        return list;
    }
}