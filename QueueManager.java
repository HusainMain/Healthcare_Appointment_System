import java.util.*;

class QueueManager {
    Doctor             doctor;
    Queue<Appointment> appointmentQueue;

    QueueManager(Doctor doctor) {
        this.doctor           = doctor;
        this.appointmentQueue = new LinkedList<>();
    }

    /** Add a new appointment to the back of the queue. */
    void addAppointment(Appointment appointment) {
        appointmentQueue.add(appointment);
    }

    /** Remove and return the first appointment (doctor done with current patient). */
    Appointment removeHead() {
        return appointmentQueue.poll();
    }

    /** Cancel a specific appointment by ID. Returns true if found and removed. */
    boolean cancelById(int id) {
        return appointmentQueue.removeIf(a -> a.appointmentId == id);
    }

    /** How many appointments are currently waiting. */
    int getQueueSize() {
        return appointmentQueue.size();
    }

    /** Print a formatted table of all queued appointments. */
    void displayQueue() {
        System.out.println("  Doctor : " + doctor.name + "  |  " + doctor.specialization);
        if (appointmentQueue.isEmpty()) {
            System.out.println("  [i] No appointments scheduled.\n");
            return;
        }
        String line = "  +-----+----------+----------------------+--------------------------+";
        System.out.println(line);
        System.out.printf( "  | %-3s | %-8s | %-20s | %-24s |%n",
                           "Pos", "Appt ID", "Patient", "Sickness");
        System.out.println(line);
        int pos = 1;
        for (Appointment a : appointmentQueue) {
            String sickness = a.patient.sickness.length() > 24
                              ? a.patient.sickness.substring(0, 22) + ".."
                              : a.patient.sickness;
            System.out.printf("  | %-3d | %-8d | %-20s | %-24s |%n",
                              pos++, a.appointmentId, a.patient.name, sickness);
        }
        System.out.println(line);
    }
}
