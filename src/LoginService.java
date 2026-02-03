import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class LoginService {

    public boolean login(String username, String password) {

        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "");

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(
                    "SELECT * FROM users WHERE username='" +
                            username + "' AND password='" + password + "'");

            return rs.next();

        } catch (Exception e) {
            return false;
        }
    }
}
