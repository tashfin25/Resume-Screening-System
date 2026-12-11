package resumescreening;

import java.sql.*;

public class CandidateDAO {

    public void addCandidate(Candidate c) throws SQLException {
        String sql = "INSERT INTO candidates(name,email,skills,resume_path,score) "
                   + "VALUES(?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.name);
            ps.setString(2, c.email);
            ps.setString(3, c.getSkills());
            ps.setString(4, c.getResumePath());
            ps.setDouble(5, c.getScore());
            ps.executeUpdate();
        }
    }

    public void viewCandidates() throws SQLException {
        String sql = "SELECT * FROM candidates ORDER BY id";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- CANDIDATE LIST ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Skills: " + rs.getString("skills"));
                System.out.println("Resume: " + rs.getString("resume_path"));
                System.out.printf("Match: %.2f%%%n", rs.getDouble("score"));
                System.out.println("----------------------");
            }
        }
    }

    public void updateEmail(int id, String email) throws SQLException {
        String sql = "UPDATE candidates SET email=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Email updated." : "Candidate ID not found.");
        }
    }

    public void deleteCandidate(int id) throws SQLException {
        String sql = "DELETE FROM candidates WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Candidate deleted." : "Candidate ID not found.");
        }
    }
}
