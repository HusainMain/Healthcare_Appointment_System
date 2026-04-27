class Doctor extends Person {
    String specialization;
    int    experience;
    String visitFor;

    Doctor(String name, String gender, int age,
           String specialization, int experience, String visitFor) {
        super(name, gender, age);
        this.specialization = specialization;
        this.experience     = experience;
        this.visitFor       = visitFor;
    }

    void displayInfo() {
        System.out.println("  Name           : " + name);
        System.out.println("  Gender         : " + gender);
        System.out.println("  Age            : " + age);
        System.out.println("  Specialization : " + specialization);
        System.out.println("  Experience     : " + experience + " years");
        System.out.println("  Treats         : " + visitFor);
    }
}
