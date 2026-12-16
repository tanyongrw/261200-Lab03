public class Main {

    public static void main(String[] args) {

        int currentYear = 2026;

        // Test patient with valid information
        Patient validPatient = new Patient(
                1001, "John Doe", 1978,
                175.5, 78.0, "A", "123-456-7890");

        System.out.println("=== Valid Patient ===");
        System.out.println(validPatient.getDetails(currentYear));
        System.out.println();

        // Test patient with invalid information
        Patient invalidPatient = new Patient(
                1002, "Joe Dohn", 1990,
                -160.0, -65.0, "C", "123");

        System.out.println("=== Invalid Patient ===");
        System.out.println(invalidPatient.getDetails(currentYear));
        System.out.println();

        // Test constructor chaining with default values
        Patient defaultPatient = new Patient(
                1003, "Jane Doe", 2000, 165.0, 55.0);

        System.out.println("=== Constructor Chaining ===");
        System.out.println(defaultPatient.getDetails(currentYear));
        System.out.println();

        // Test the new getter methods
        System.out.println("=== Getter Methods ===");
        System.out.println("Blood Group: " +
                validPatient.getBloodGroup());
        System.out.println("Phone Number: " +
                validPatient.getPhoneNumber());
        System.out.println();

        // Test BMI calculation
        System.out.println("=== BMI Calculation ===");
        System.out.printf("Patient BMI: %.2f%n",
                validPatient.getBMI());
        System.out.println();

        // Test age calculation with an invalid current year
        System.out.println("=== Invalid Current Year ===");
        System.out.println("Patient Age: " +
                validPatient.getAge(1026));
    }
}