import java.util.InputMismatchException;
import java.util.Scanner;

// ===== Base Class =====
class Area {
    protected String name;
    protected int occupants;
    protected boolean[] lights = new boolean[3];

    public Area(String name) {
        this.name = name;
        this.occupants = 0;
        for (int i = 0; i < 3; i++) lights[i] = false;
    }

    public void addOccupants(int n) {
        occupants += n;
    }

    public void removeOccupants(int n) {
        occupants = Math.max(0, occupants - n);
    }

    public void switchOnLight(int num) {
        if (num >= 1 && num <= 3) lights[num - 1] = true;
    }

    public void switchOffLight(int num) {
        if (num >= 1 && num <= 3) lights[num - 1] = false;
    }

    public void reportStatus() {
        System.out.println("\n--- " + name + " Status ---");
        System.out.println("Occupants: " + occupants);
        for (int i = 0; i < lights.length; i++) {
            System.out.println("Light " + (i + 1) + ": " + (lights[i] ? "ON" : "OFF"));
        }
        System.out.println("----------------------------\n");
    }
}

// ===== Subclass 1 =====
class GymArea extends Area {
    public GymArea() {
        super("Gym Area");
    }
}

// ===== Subclass 2 =====
class SwimmingArea extends Area {
    public SwimmingArea() {
        super("Swimming Pool Area");
    }
}

// ===== Main Program =====
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GymArea gym = new GymArea();
        SwimmingArea pool = new SwimmingArea();
        Area activeArea = gym; // default active area

        char choice;
        do {
            System.out.println("=== Accommodation Control Menu ===");
            System.out.println("S – Select active area (G = Gym, P = Swimming)");
            System.out.println("W – Add occupants");
            System.out.println("X – Remove occupants");
            System.out.println("Y – Switch ON light (1–3)");
            System.out.println("Z – Switch OFF light (1–3)");
            System.out.println("R – Report status");
            System.out.println("Q – Quit program");
            System.out.print("Enter your choice: ");

            choice = input.next().toUpperCase().charAt(0);

            switch (choice) {
                case 'S':
                    System.out.print("Select area (G/P): ");
                    char area = input.next().toUpperCase().charAt(0);
                    if (area == 'G') {
                        activeArea = gym;
                        System.out.println("Gym Area selected.");
                    } else if (area == 'P') {
                        activeArea = pool;
                        System.out.println("Swimming Area selected.");
                    } else {
                        System.out.println("Invalid area selection!");
                    }
                    break;

                case 'W':
                    System.out.print("Enter number of occupants to add: ");
                    int add = getValidInt(input);
                    activeArea.addOccupants(add);
                    System.out.println(add + " occupants added.");
                    break;

                case 'X':
                    System.out.print("Enter number of occupants to remove: ");
                    int remove = getValidInt(input);
                    activeArea.removeOccupants(remove);
                    System.out.println(remove + " occupants removed.");
                    break;

                case 'Y':
                    System.out.print("Enter light number (1–3) to switch ON: ");
                    int onLight = getValidLight(input);
                    activeArea.switchOnLight(onLight);
                    System.out.println("Light " + onLight + " switched ON.");
                    break;

                case 'Z':
                    System.out.print("Enter light number (1–3) to switch OFF: ");
                    int offLight = getValidLight(input);
                    activeArea.switchOffLight(offLight);
                    System.out.println("Light " + offLight + " switched OFF.");
                    break;

                case 'R':
                    activeArea.reportStatus();
                    break;

                case 'Q':
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again!");
            }
        } while (choice != 'Q');

        input.close();
    }

    // --- Helper Methods ---
    private static int getValidInt(Scanner input) {
        while (true) {
            try {
                return input.nextInt();
            } catch (InputMismatchException e) {
                System.out.print("Invalid input! Please enter an integer: ");
                input.next();
            }
        }
    }

    private static int getValidLight(Scanner input) {
        int num;
        while (true) {
            num = getValidInt(input);
            if (num >= 1 && num <= 3) return num;
            System.out.print("Invalid light number! Enter 1, 2, or 3: ");
        }
    }
}
