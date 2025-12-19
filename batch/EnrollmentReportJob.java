public class EnrollmentReportJob {

    public static void main(String[] args) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/sis",
                "postgres", "postgres"
        );

        String sql = """
            SELECT c.course_code, COUNT(e.enrollment_id) AS total_students
            FROM courses c
            JOIN enrollments e ON c.course_id = e.course_id
            GROUP BY c.course_code
        """;

        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        FileWriter writer = new FileWriter("enrollment_report.csv");
        writer.write("Course,Total Students\n");

        while (rs.next()) {
            writer.write(rs.getString(1) + "," + rs.getInt(2) + "\n");
        }

        writer.close();
        conn.close();
    }
}
