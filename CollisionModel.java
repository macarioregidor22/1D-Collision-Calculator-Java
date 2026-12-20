/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package collisionmodel;

/**
 *
 * @author RegidorBSECE
 */
public class CollisionModel {
    
 // 1. Private encapsulated attributes
    private double mass1;        // m1 in kg (must be > 0)
    private double mass2;        // m2 in kg (must be > 0)
    private double initialVel1;  // v1i in m/s
    private double initialVel2;  // v2i in m/s
    private double restitution;  // e: 0.0 (perfectly inelastic) to 1.0 (elastic)

    // 2. Default constructor (sets safe default values)
    public CollisionModel() {
        setMass1(2.0);
        setMass2(3.0);
        setInitialVel1(5.0);
        setInitialVel2(-2.0);
        setRestitution(1.0);
    }

    // 3. Parameterized constructor routing inputs through validated setters
    public CollisionModel(double mass1, double mass2, double initialVel1, double initialVel2, double restitution) {
        setMass1(mass1);
        setMass2(mass2);
        setInitialVel1(initialVel1);
        setInitialVel2(initialVel2);
        setRestitution(restitution);
    }

    // 4. Validated Mutators (Setters)
    public void setMass1(double mass1) {
        if (mass1 <= 0) {
            System.out.println("Error: Mass 1 must be positive (> 0 kg). Defaulting to 1.0 kg.");
            this.mass1 = 1.0;
        } else {
            this.mass1 = mass1;
        }
    }

    public void setMass2(double mass2) {
        if (mass2 <= 0) {
            System.out.println("Error: Mass 2 must be positive (> 0 kg). Defaulting to 1.0 kg.");
            this.mass2 = 1.0;
        } else {
            this.mass2 = mass2;
        }
    }

    public void setInitialVel1(double initialVel1) {
        this.initialVel1 = initialVel1;
    }

    public void setInitialVel2(double initialVel2) {
        this.initialVel2 = initialVel2;
    }

    public void setRestitution(double restitution) {
        if (restitution < 0.0 || restitution > 1.0) {
            System.out.println("Error: Coefficient of restitution (e) must be between 0.0 and 1.0. Defaulting to 1.0 (elastic).");
            this.restitution = 1.0;
        } else {
            this.restitution = restitution;
        }
    }

    // 5. Accessors (Getters)
    public double getMass1() {
        return mass1;
    }

    public double getMass2() {
        return mass2;
    }

    public double getInitialVel1() {
        return initialVel1;
    }

    public double getInitialVel2() {
        return initialVel2;
    }

    public double getRestitution() {
        return restitution;
    }

    // 6. Behavioral & Computational Methods (At least 5 required)

    // Method 1: Total initial linear momentum (kg*m/s)
    public double getInitialMomentum() {
        return (mass1 * initialVel1) + (mass2 * initialVel2);
    }

    // Method 2: Final velocity of object 1 after collision (m/s)
    public double getFinalVelocity1() {
        double totalMass = mass1 + mass2;
        return ((mass1 * initialVel1) + (mass2 * initialVel2) + (mass2 * restitution * (initialVel2 - initialVel1))) / totalMass;
    }

    // Method 3: Final velocity of object 2 after collision (m/s)
    public double getFinalVelocity2() {
        double totalMass = mass1 + mass2;
        return ((mass1 * initialVel1) + (mass2 * initialVel2) + (mass1 * restitution * (initialVel1 - initialVel2))) / totalMass;
    }

    // Method 4: Total final linear momentum (kg*m/s) — verifies conservation
    public double getFinalMomentum() {
        return (mass1 * getFinalVelocity1()) + (mass2 * getFinalVelocity2());
    }

    // Method 5: Total initial kinetic energy (Joules)
    public double getInitialKineticEnergy() {
        return (0.5 * mass1 * initialVel1 * initialVel1) + (0.5 * mass2 * initialVel2 * initialVel2);
    }

    // Method 6: Total final kinetic energy (Joules)
    public double getFinalKineticEnergy() {
        double v1f = getFinalVelocity1();
        double v2f = getFinalVelocity2();
        return (0.5 * mass1 * v1f * v1f) + (0.5 * mass2 * v2f * v2f);
    }

    // Method 7: Kinetic energy lost during collision (Joules)
    public double getKineticEnergyLoss() {
        return getInitialKineticEnergy() - getFinalKineticEnergy();
    }

    // Method 8: Percentage of kinetic energy lost (%)
    public double getPercentEnergyLoss() {
        double keInitial = getInitialKineticEnergy();
        if (keInitial == 0.0) {
            return 0.0; // Avoid division by zero if both objects start at rest
        }
        return (getKineticEnergyLoss() / keInitial) * 100.0;
    }

    // Method 9: Classify collision type based on restitution (e)
    public String getCollisionType() {
        if (restitution == 1.0) {
            return "Perfectly Elastic";
        } else if (restitution == 0.0) {
            return "Perfectly Inelastic";
        } else {
            return "Partially Inelastic";
        }
    }
}
