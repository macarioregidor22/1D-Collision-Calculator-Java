/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package collisionmodel;

import java.util.Scanner;

/**
 *
 * @author RegidorBSECE
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=====================================================");
        System.out.println("   1D ELASTIC & INELASTIC COLLISION CALCULATOR");
        System.out.println("=====================================================");

        // Gather user inputs
        System.out.print("Enter Mass 1 (kg): ");
        double m1 = readDouble(scanner);

        System.out.print("Enter Mass 2 (kg): ");
        double m2 = readDouble(scanner);

        System.out.print("Enter Initial Velocity 1 (m/s): ");
        double v1i = readDouble(scanner);

        System.out.print("Enter Initial Velocity 2 (m/s): ");
        double v2i = readDouble(scanner);

        System.out.print("Enter Coefficient of Restitution e (0.0 to 1.0): ");
        double e = readDouble(scanner);

        // Instantiate the model class
        CollisionModel model = new CollisionModel(m1, m2, v1i, v2i, e);

        // Display single-point summary
        System.out.println("\n--- COLLISION SUMMARY ---");
        System.out.printf("Collision Type       : %s (e = %.2f)%n", model.getCollisionType(), model.getRestitution());
        System.out.printf("Initial Momentum (pi): %.4f kg*m/s%n", model.getInitialMomentum());
        System.out.printf("Final Momentum (pf)  : %.4f kg*m/s%n", model.getFinalMomentum());
        System.out.printf("Final Velocity 1(v1f): %.4f m/s%n", model.getFinalVelocity1());
        System.out.printf("Final Velocity 2(v2f): %.4f m/s%n", model.getFinalVelocity2());
        System.out.printf("Initial KE (KEi)     : %.4f J%n", model.getInitialKineticEnergy());
        System.out.printf("Final KE (KEf)       : %.4f J%n", model.getFinalKineticEnergy());
        System.out.printf("KE Lost (delta KE)   : %.4f J (%.2f%%)%n", model.getKineticEnergyLoss(), model.getPercentEnergyLoss());

        // Parametric Sweep Table: sweeping restitution (e) from 0.0 to 1.0
        System.out.println("\n--- PARAMETRIC SWEEP: VARYING RESTITUTION (e) ---");
        double[] eValues = {0.0, 0.2, 0.4, 0.6, 0.8, 1.0};

        System.out.printf("%-6s | %-12s | %-12s | %-12s | %-12s | %-10s%n",
                "e", "v1f (m/s)", "v2f (m/s)", "KEf (J)", "KE Lost (J)", "Loss (%)");
        System.out.println("----------------------------------------------------------------------------");

        // Save original e so we can restore it after the sweep
        double originalE = model.getRestitution();

        for (double sweepE : eValues) {
            model.setRestitution(sweepE);
            System.out.printf("%-6.2f | %-12.4f | %-12.4f | %-12.4f | %-12.4f | %-9.2f%%%n",
                    sweepE,
                    model.getFinalVelocity1(),
                    model.getFinalVelocity2(),
                    model.getFinalKineticEnergy(),
                    model.getKineticEnergyLoss(),
                    model.getPercentEnergyLoss());
        }

        // Restore original value
        model.setRestitution(originalE);

        scanner.close();
    }

    // Helper method to safely read a double without crashing on bad text input
    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Please enter a valid number: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}