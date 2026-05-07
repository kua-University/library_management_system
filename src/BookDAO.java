import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public void addBook(String title, String author) {

        String sql = "INSERT INTO books(title, author) VALUES(?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, author);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<String> getBooks() {

        List<String> list = new ArrayList<>();

        String sql = "SELECT * FROM books ORDER BY id";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(rs.getInt("id") + " | " +
                         rs.getString("title") + " | " +
                         rs.getString("author"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}