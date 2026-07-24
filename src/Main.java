public class Main {

    public static void main(String[] args) {

        Radar radar = new Radar();

        radar.setter("ABC1234", "20/7/2026", "Car", 100, false);

        Violation violation = new Violation();

        violation.check(radar);

        DataFormatter formatter = new DataFormatter();

        formatter.print(violation, radar);
    }
}