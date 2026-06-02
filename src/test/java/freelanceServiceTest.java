

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import ru.netology.freelanceCalculator.services.freelanceService;

public class freelanceServiceTest {

    @ParameterizedTest
    //@CsvSource({
        //    "3, 10000, 3000, 20000",
         //   "2,100000, 60000, 150000"
   // })
    @CsvFileSource(files ="src/test/resources/bonus.csv")
    public void freelanceService(
            int expected,
            int income,
            int expenses,
            int threshold
    ) {
        freelanceService service = new freelanceService();

        // int expected = 3;

        int actual = service.calculate(income, expenses, threshold);

        Assertions.assertEquals(expected, actual);
    }

    //  @Test
    //  public void shouldCalculate() {
    //      freelanceService service = new freelanceService();
    //     int expected = 2;
    //      int actual = service.calculate(100_000, 60_000, 150_000);

    //      Assertions.assertEquals(expected, actual);
    //   }

}

