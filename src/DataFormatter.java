public class DataFormatter {
    public void print(Violation violation, Radar radar) {

        System.out.println(
                "Traffic fine for "
                        + radar.getCarType()
                        + " "
                        + radar.getPlateNumber()
        );

        System.out.println(
                "Total amount "
                        + violation.total
        );

        System.out.println("Violations:");

        if (violation.vec.isEmpty()) {
            System.out.println("empty");
        }
        else {
            for (String violationMessage : violation.vec) {
                System.out.println(violationMessage);
            }
        }
    }
}
