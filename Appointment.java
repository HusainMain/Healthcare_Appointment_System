class Appointment {
    static int nextId = 2001;
    int appointmentId;      // instance field — unique to each appointment
    Doctor  doctor;
    Patient patient;

    Appointment(Doctor doctor, Patient patient) {
        this.doctor        = doctor;
        this.patient       = patient;
        this.appointmentId = ++nextId;  // assign THEN increment
    }

    void displayInfo() {
        System.out.println("  Appointment ID : " + appointmentId);
        System.out.println("  Doctor         : " + doctor.name + " (" + doctor.specialization + ")");
        System.out.println("  Patient        : " + patient.name);
        System.out.println("  Sickness       : " + patient.sickness);
    }
}