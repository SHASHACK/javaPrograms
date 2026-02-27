package Oracle;

import java.sql.Timestamp;
import java.util.List;

public class Doctor {
    String name;
    int availibility[];
    int rating;
    int ratePerHour;
    List<String> specialization;

    public Doctor(String name, int[] availibility, int rating, int ratePerHour, List<String> specialization) {
        this.name = name;
        this.availibility = availibility;
        this.rating = rating;
        this.ratePerHour = ratePerHour;
        this.specialization = specialization;
    }
}
