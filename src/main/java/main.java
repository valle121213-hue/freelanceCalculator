import ru.netology.freelanceCalculator.services.freelanceService;

public class main {

    public static void main(String[] args) {
        freelanceService service = new freelanceService();

        int freeMonths = service.calculate (10_000, 3_000, 20_000);
        System.out.println("Месяца отдыха " + freeMonths);


    }

}
