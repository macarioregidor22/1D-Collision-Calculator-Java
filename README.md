# 1D Elastic & Inelastic Momentum Collision Calculator

**Author:** Macario F. Regidor (`RegidorBSECE`)  
**Course / Track:** Final Exam Project — Student #32, Track C (Introductory Engineering Physics)  
**Language:** Java (Apache NetBeans IDE 22)

## Overview
A Java console application that simulates and analyzes 1D collisions between two masses using the laws of conservation of momentum and kinetic energy. The program computes final velocities, momentum, kinetic energy loss, and collision classification across a variable coefficient of restitution ($e \in [0, 1]$), and outputs a formatted parametric sweep table.

## Project Architecture
The project uses a two-class encapsulated design inside the `collisionmodel` package:

* **`CollisionModel.java`** — Stores collision parameters (`m1`, `m2`, `v1i`, `v2i`, `e`) as private attributes with validation, and provides computational methods for:
  * Collision type classification (perfectly inelastic, inelastic, or elastic)
  * Initial and final total momentum ($p_i, p_f$)
  * Final velocities ($v_{1f}, v_{2f}$)
  * Initial and final kinetic energy ($KE_i, KE_f$)
  * Kinetic energy loss ($\Delta KE$) and percent energy loss
* **`Main.java`** — Gathers user input via `Scanner`, instantiates `CollisionModel`, prints the single-point collision summary, and runs a parametric sweep varying $e$ from `0.0` to `1.0` formatted with `System.out.printf`.

## AI-Usage Disclosure
An AI assistant (Gemini) was used during development to assist with:
* Structuring the encapsulated two-class Java design (`Main` and `CollisionModel`) and verifying the 1D collision physics formulas.
* Help the author the proper code and correcting the errors.
* Help the author with step by step process on how to do it properly.
* Help the author to put the comments
* Formatting the console output and parametric sweep table using `System.out.printf`.
* Troubleshooting Apache NetBeans IDE build, package naming, and class-name configuration issues (such as `ClassNotFoundException`).
* Drafting and formatting this `README.md` documentation.

All source code was reviewed, integrated, compiled, and tested by the author.
## How to Compile and Run
### Using Terminal / Command Prompt
1. Open a terminal inside the folder containing `CollisionModel.java` and `Main.java`.
2. Compile both files:
   ```bash
   javac CollisionModel.java Main.java
