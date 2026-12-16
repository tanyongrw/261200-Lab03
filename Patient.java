//650610855 Rudjaya Witthayaprapakorn
public class Patient {

    // Patient information
    private int id;              // Patient's ID
    private String name;         // Patient's full name
    private int birthYear;       // Year of birth (CE)
    private double height;       // Height in centimeters
    private double weight;       // Weight in kilograms
    private String bloodGroup;   // ABO blood group
    private String phoneNumber;  // Patient's phone number

    // Check if the patient's name is valid
    private boolean validateNameLength(String name) {
        return name != null && name.length() <= 30
                && !name.trim().isEmpty();
    }

    // Check if the blood group is A, B, AB or O
    private boolean validateBloodGroup(String bloodGroup) {
        return "A".equals(bloodGroup) ||
                "B".equals(bloodGroup) ||
                "AB".equals(bloodGroup) ||
                "O".equals(bloodGroup);
    }

    // Check if the phone number has a valid format
    private boolean validatePhoneNumber(String phoneNumber) {
        return phoneNumber != null &&
                phoneNumber.matches("\\d{10}|\\d{3}-\\d{3}-\\d{4}");
    }

    // Constructor with default blood group and phone number
    public Patient(int id, String name, int birthYear,
                   double height, double weight) {

        // Constructor chaining
        this(id, name, birthYear, height, weight,
                "Unknown", "Unknown");
    }

    // Constructor with all patient information
    public Patient(int id, String name, int birthYear,
                   double height, double weight,
                   String bloodGroup, String phoneNumber) {

        this.id = id;

        // Validate patient's name
        if (validateNameLength(name))
            this.name = name;
        else
            this.name = "Unknown";

        // Validate birth year
        if (birthYear > 0 && birthYear <= 2026)
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;

        // Validate height between 30 and 300 cm
        if (30 <= height && height <= 300)
            this.height = height;
        else
            this.height = 160;

        // Validate weight between 0.5 and 500 kg
        if (0.5 <= weight && weight <= 500)
            this.weight = weight;
        else
            this.weight = 60;

        // Validate blood group
        if (validateBloodGroup(bloodGroup))
            this.bloodGroup = bloodGroup;
        else
            this.bloodGroup = "Unknown";

        // Validate phone number
        if (validatePhoneNumber(phoneNumber))
            this.phoneNumber = phoneNumber;
        else
            this.phoneNumber = "Unknown";
    }

    // Getter methods for patient information
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Calculate the patient's age
    public double getAge(int currentYear) {
        if (currentYear > 2000 && currentYear >= birthYear)
            return currentYear - birthYear;

        return -1;
    }

    // Calculate BMI using weight (kg) and height (m)
    public double getBMI() {

        // Convert height from centimeters to meters
        double heightInMeters = height / 100.0;

        return weight / (heightInMeters * heightInMeters);
    }

    // Return all patient information as a string
    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber + "\n" +
                String.format("Patient BMI: %.2f", getBMI());
    }
}