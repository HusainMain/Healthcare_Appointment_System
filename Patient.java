class Patient extends Person {
    static int nextId = 1001;
    int patientId;          // instance field — unique to each patient
    String sickness;

    Patient(String name, String gender, int age, String sickness) {
        super(name, gender, age);
        this.sickness   = sickness;
        this.patientId  = ++nextId;  // assign THEN increment so each gets their own ID
    }

    void displayInfo() {
        System.out.println("  Name       : " + name);
        System.out.println("  Gender     : " + gender);
        System.out.println("  Age        : " + age);
        System.out.println("  Patient ID : " + patientId);
        System.out.println("  Sickness   : " + sickness);
    }
}
