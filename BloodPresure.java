
public class BloodPresure {

    public enum Category {LOW, NORMAL, AT_RISK, HIGH}

    public static Category classify(int systolic, int diastolic) {
        if (systolic < 70 || systolic > 250) {
            throw new IllegalArgumentException("systolic อยู่ในช่วง 70-250: " + systolic);
        }
        if (diastolic < 40 || diastolic > 150) {
            throw new IllegalArgumentException("diastolic อยู่ในช่วง 40-150: " + diastolic);
        }
        if (systolic > diastolic) {
            throw new IllegalArgumentException("systolic ต้องมากกว่า diastolic");
        }

        if (systolic > 140 || diastolic >= 90) {
            return Category.HIGH;
        }
        if (systolic >= 120 || diastolic >= 80) {
            return Category.AT_RISK;
        }
        if (systolic < 90 || diastolic < 60) {
            return Category.LOW;
        }
        return Category.NORMAL;
    }
}
