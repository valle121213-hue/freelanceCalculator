import ru.netology.freelanceCalculator.services.FreelanceService;

public class main {

    public static void main(String[] args) {
        FreelanceService service = new FreelanceService();

        int freeMonths = service.calculate (10_000, 3_000, 20_000);
        System.out.println("Месяца отдыха " + freeMonths);


    }

}
