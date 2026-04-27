import java.util.*;

public class Main {

    // ─── Doctors with real names ───────────────────────────────────────────────
    static Doctor[] doctors = {
        new Doctor("Dr. Aisha Khan",    "Female", 48, "Cardiologist",      20, "Heart problems & cardiac care"),
        new Doctor("Dr. Ravi Sharma",   "Male",   52, "General Physician", 25, "Routine check-ups, fever, flu"),
        new Doctor("Dr. Priya Patel",   "Female", 38, "Pediatrician",      15, "Child healthcare & vaccinations"),
        new Doctor("Dr. Mehmet Yilmaz", "Male",   44, "Dermatologist",     18, "Skin, hair, and nail issues"),
        new Doctor("Dr. Sara Nguyen",   "Female", 41, "Gynecologist",      16, "Women's health & maternity"),
        new Doctor("Dr. Carlos Reyes",  "Male",   50, "Orthopedic",        22, "Bone fractures and joint pain"),
        new Doctor("Dr. Emily Clarke",  "Female", 36, "Dentist",           12, "Oral health & dental surgeries")
    };

    // ─── One QueueManager per doctor ──────────────────────────────────────────
    static QueueManager[] queues = new QueueManager[doctors.length];

    static {
        for (int i = 0; i < doctors.length; i++) {
            queues[i] = new QueueManager(doctors[i]);
        }
    }

    static Scanner sc = new Scanner(System.in);

    // ==========================================================================
    //  DISPLAY HELPERS
    // ==========================================================================

    static void printBanner() {
        System.out.println();
        System.out.println("  +======================================================+");
        System.out.println("  |       ***  HEALTHCARE APPOINTMENT SYSTEM  ***        |");
        System.out.println("  +======================================================+");
        System.out.println();
    }

    static void printDivider() {
        System.out.println("\n  ------------------------------------------------------\n");
    }

    static void printMenu() {
        System.out.println("  +------------------------------------------+");
        System.out.println("  |                MAIN MENU                 |");
        System.out.println("  +------------------------------------------+");
        System.out.println("  |  [1]  Book Appointment                   |");
        System.out.println("  |  [2]  Cancel Appointment                 |");
        System.out.println("  |  [3]  View Appointments (Queue)          |");
        System.out.println("  |  [4]  View All Doctors                   |");
        System.out.println("  |  [5]  Exit                               |");
        System.out.println("  +------------------------------------------+");
        System.out.print("  >>  Enter your choice: ");
    }

    /** Prints all doctors as a formatted table. */
    static void printDoctorTable() {
        String line = "  +----+----------------------+----------------------+------------+------------------------------+";
        System.out.println(line);
        System.out.printf("  | %-2s | %-20s | %-20s | %-10s | %-28s |%n",
                          "#", "Name", "Specialization", "Experience", "Treats");
        System.out.println(line);
        for (int i = 0; i < doctors.length; i++) {
            Doctor d = doctors[i];
            String treats = d.visitFor.length() > 28
                            ? d.visitFor.substring(0, 26) + ".." : d.visitFor;
            System.out.printf("  | %-2d | %-20s | %-20s | %-10s | %-28s |%n",
                              (i + 1), d.name, d.specialization,
                              d.experience + " yrs", treats);
        }
        System.out.println(line);
    }

    /** Prints a compact numbered doctor list for selection prompts. */
    static void printDoctorList() {
        System.out.println("  +----+------------------------------------------------+");
        for (int i = 0; i < doctors.length; i++) {
            System.out.printf("  | %-2d | %-46s |%n",
                              (i + 1), doctors[i].name + "  -  " + doctors[i].specialization);
        }
        System.out.println("  +----+------------------------------------------------+");
        System.out.print("  >>  Enter your choice: ");
    }

    // ==========================================================================
    //  INPUT HELPER — safe integer read that never crashes on bad input
    // ==========================================================================

    static int readInt(String prompt) {
        while (true) {
            if (!prompt.isEmpty()) System.out.print(prompt);
            if (sc.hasNextInt()) {
                int val = sc.nextInt();
                sc.nextLine();   // consume trailing newline
                return val;
            } else {
                System.out.println("  [!] Invalid input — please enter a number.");
                sc.nextLine();
            }
        }
    }

    // ==========================================================================
    //  MAIN
    // ==========================================================================

    public static void main(String[] args) {
        printBanner();
        System.out.println("  Our Available Doctors:\n");
        printDoctorTable();

        while (true) {
            printDivider();
            printMenu();
            int choice = readInt("");
            printDivider();

            switch (choice) {
                case 1: scheduleAppointment(); break;
                case 2: cancelAppointment();   break;
                case 3: viewAppointments();    break;
                case 4: viewDoctors();         break;
                case 5:
                    System.out.println("  Thank you for using the Healthcare Appointment System. Goodbye!");
                    System.out.println();
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("  [!] Invalid choice. Please select a number between 1 and 5.");
            }
        }
    }

    // ==========================================================================
    //  1. SCHEDULE APPOINTMENT
    // ==========================================================================

    static void scheduleAppointment() {
        System.out.println("  ===  BOOK AN APPOINTMENT  ===\n");

        // Collect patient info (readInt already consumed the trailing newline
        // from the menu selection, so sc.nextLine() is safe here)
        System.out.print("  Enter your full name    : ");
        String name = sc.nextLine().trim();

        System.out.print("  Enter your gender       : ");
        String gender = sc.nextLine().trim();

        int age = readInt("  Enter your age          : ");

        System.out.print("  Describe your symptoms  : ");
        String sickness = sc.nextLine().trim();

        if (name.isEmpty() || gender.isEmpty() || sickness.isEmpty()) {
            System.out.println("  [X] Fields cannot be empty. Appointment not created.");
            return;
        }

        Patient patient = new Patient(name, gender, age, sickness);

        System.out.println("\n  Select a doctor:");
        printDoctorList();
        int doctorChoice = readInt("") - 1;

        if (doctorChoice < 0 || doctorChoice >= doctors.length) {
            System.out.println("  [X] Invalid doctor selection.");
            return;
        }

        Appointment appt = new Appointment(doctors[doctorChoice], patient);
        queues[doctorChoice].addAppointment(appt);

        int queuePos = queues[doctorChoice].getQueueSize();
        boolean isFirst = (queuePos == 1);

        // Confirmation card
        System.out.println();
        System.out.println("  +====================================================+");
        System.out.println(isFirst
            ? "  |          [OK] APPOINTMENT CONFIRMED!              |"
            : "  |          [..] ADDED TO QUEUE                      |");
        System.out.println("  +====================================================+");
        System.out.printf( "  |  Appt ID    : %-36d|%n", appt.appointmentId);
        System.out.printf( "  |  Doctor     : %-36s|%n", doctors[doctorChoice].name);
        System.out.printf( "  |  Patient    : %-36s|%n", patient.name);
        System.out.printf( "  |  Symptoms   : %-36s|%n", patient.sickness);
        if (isFirst) {
            System.out.printf("  |  Status     : %-36s|%n", "You are next!");
        } else {
            System.out.printf("  |  Queue Pos  : %-36s|%n",
                              "#" + queuePos + "  (" + (queuePos - 1) + " patient(s) ahead)");
        }
        System.out.println("  +====================================================+");
    }

    // ==========================================================================
    //  2. CANCEL APPOINTMENT
    // ==========================================================================

    static void cancelAppointment() {
        System.out.println("  ===  CANCEL APPOINTMENT  ===\n");
        System.out.println("  How would you like to cancel?");
        System.out.println("  [1]  By Appointment ID  (cancel your own specific booking)");
        System.out.println("  [2]  Remove first in queue  (doctor done with current patient)");
        int mode = readInt("  >>  Enter your choice: ");

        if (mode == 1) {
            // --- Cancel by ID ---
            int id = readInt("  Enter Appointment ID to cancel: ");
            boolean found = false;
            for (int i = 0; i < queues.length; i++) {
                if (queues[i].cancelById(id)) {
                    System.out.println("  [OK] Appointment #" + id + " cancelled successfully.");
                    System.out.println("  [i]  Remaining queue for "
                                       + doctors[i].name + ": "
                                       + queues[i].getQueueSize() + " patient(s).");
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("  [X] No appointment found with ID " + id + ".");
            }

        } else if (mode == 2) {
            // --- Remove head of queue ---
            System.out.println("\n  Select doctor:");
            printDoctorList();
            int choice = readInt("") - 1;

            if (choice < 0 || choice >= queues.length) {
                System.out.println("  [X] Invalid selection.");
                return;
            }
            if (queues[choice].getQueueSize() == 0) {
                System.out.println("  [i] No appointments scheduled for " + doctors[choice].name + ".");
            } else {
                Appointment removed = queues[choice].removeHead();
                System.out.println("  [OK] Appointment #" + removed.appointmentId
                                   + " for patient " + removed.patient.name + " has been removed.");
                if (queues[choice].getQueueSize() > 0) {
                    Appointment next = queues[choice].appointmentQueue.peek();
                    System.out.println("  [->] Next patient: " + next.patient.name
                                       + "  (Appt ID: " + next.appointmentId + ")");
                } else {
                    System.out.println("  [i]  Queue is now empty for " + doctors[choice].name + ".");
                }
            }

        } else {
            System.out.println("  [!] Invalid choice.");
        }
    }

    // ==========================================================================
    //  3. VIEW APPOINTMENTS
    // ==========================================================================

    static void viewAppointments() {
        System.out.println("  ===  VIEW APPOINTMENT QUEUE  ===\n");
        System.out.println("  Select a doctor:");
        printDoctorList();
        int choice = readInt("") - 1;

        if (choice < 0 || choice >= queues.length) {
            System.out.println("  [X] Invalid selection.");
            return;
        }
        System.out.println();
        queues[choice].displayQueue();
    }

    // ==========================================================================
    //  4. VIEW DOCTORS
    // ==========================================================================

    static void viewDoctors() {
        System.out.println("  ===  OUR DOCTORS  ===\n");
        printDoctorTable();
    }
}
