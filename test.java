public class test {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:postgresql://localhost:5432/Baseball";
        String user = "your_user";
        String password = "your_password";

        String query = Files.readString(Path.of("solutions.sql")); // or a specific query

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query);
             PrintWriter writer = new PrintWriter("results/output.txt")) {

            ResultSetMetaData meta = rs.getMetaData();
            int cols = meta.getColumnCount();

            // Write header
            for (int i = 1; i <= cols; i++)
                writer.print(meta.getColumnName(i) + "\t");
            writer.println();

            // Write rows
            while (rs.next()) {
                for (int i = 1; i <= cols; i++)
                    writer.print(rs.getString(i) + "\t");
                writer.println();
            }
        }
    }
}