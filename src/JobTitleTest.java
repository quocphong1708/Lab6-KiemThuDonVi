import static org.junit.Assert.*;
import org.junit.Test;

public class JobTitleTest {

    JobTitleValidator v = new JobTitleValidator();

    @Test
    public void testValidTitle() {
        assertTrue(v.isValidTitle("Developer"));
    }

    @Test
    public void testEmptyTitle() {
        assertFalse(v.isValidTitle(""));
    }

    @Test
    public void testLongTitle() {
        assertFalse(v.isValidTitle("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"));
    }
}
