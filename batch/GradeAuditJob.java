public class GradeAuditJob {

    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/sis",
                "postgres", "postgres"
        );

        String sql = """
            SELECT u.name, c.course_code, g.grade
            FROM grades g
            JOIN enrollments e ON g.enrollment_id = e.enrollment_id
            JOIN users u ON e.student_id = u.user_id
            JOIN courses c ON e.course_id = c.course_id
        """;

        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            System.out.println(
                    rs.getString("name") + " | " +
                            rs.getString("course_code") + " | " +
                            rs.getString("grade")
            );
        }

        conn.close();
    }
}
