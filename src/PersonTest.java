import org.junit.Test;

public class PersonTest {

    @Test(expected = IllegalArgumentException.class)
    public void testAgeNegative() {
        new Person("Phong", -1);
    }
}
