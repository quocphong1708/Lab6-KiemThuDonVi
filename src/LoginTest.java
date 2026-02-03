import static org.junit.Assert.*;
import org.junit.Test;

public class LoginTest {

    @Test
    public void testLoginSuccess() {
        LoginService service = new LoginService();
        assertTrue(service.login("admin", "123"));
    }

    @Test
    public void testLoginFail() {
        LoginService service = new LoginService();
        assertFalse(service.login("abc", "xyz"));
    }
}
