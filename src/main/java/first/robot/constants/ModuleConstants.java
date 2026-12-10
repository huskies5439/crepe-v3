// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.constants;

import org.wpilib.math.util.Units;

/** Constants for the MaxSwerveModule. */
public final class ModuleConstants {

    // Constantes de conversion d'encodeur du moteur de puissance ("driving").
    public static final double freeSpeedMoteur = 5676.0 / 60; // Free speed Neo = 5676 RPM. On converti en RPS

    public static final double circonferenceRoue = Units.inchesToMeters(3) * Math.PI;// roue de 3 pouces

    // 45 teeth on the wheel's bevel gear, 22 teeth on the first-stage spur gear, 15
    // teeth on the bevel pinion
    public static final double rapportTransmission = (45.0 * 22) / (13 * 15);// pinion choisi 13 dents (medium)
    public static final double freeSpeedRoue = (freeSpeedMoteur * circonferenceRoue) / rapportTransmission;
    public static final double conversionEncodeur = circonferenceRoue / rapportTransmission;


}
