import java.util.ArrayList;
import java.util.List;

class Violation {
    public long total = 0;
    public List<String> vec = new ArrayList<>();

    public void check(Radar radar) {

        if (radar.getCarType().equals("Car")) {

            if (!radar.getStatus()) {
                total += 100;
                vec.add("Seatbelt not fastned : 100 EGP");
            }

            if (radar.getSpeed() > 60) {

                String w = "speed of "
                        + radar.getSpeed()
                        + " exceeded max allowed 60 : 300 EGP";

                vec.add(w);
                total += 300;
            }
        }

        else if (radar.getCarType().equals("Truck")) {

            if (!radar.getStatus()) {
                vec.add("Seatbelt not fastned : 100 EGP");
                total += 100;
            }

            if (radar.getSpeed() > 80) {

                String w = "speed of "
                        + radar.getSpeed()
                        + " exceeded max allowed 80 : 300 EGP";

                vec.add(w);
                total += 300;
            }
        }

        else {
            System.out.println("NOT found");
        }
    }
}