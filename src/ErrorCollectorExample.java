import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ErrorCollector;

public class ErrorCollectorExample {

    @Rule
    public ErrorCollector collector = new ErrorCollector();

    @Test
    public void testErrors() {

        collector.addError(new Throwable("First Error"));
        collector.addError(new Throwable("Second Error"));
        collector.addError(new Throwable("Third Error"));

    }
}
