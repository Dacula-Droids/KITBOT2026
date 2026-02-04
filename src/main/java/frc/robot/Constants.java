// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.


package frc.robot;


// Change any of this if needed.
public final class Constants {
  public static class OperatorConstants {
    public static final int DRIVER_CONTROLLER_PORT = 0;
  }


  public static class DriveConstants {
    public static final int FRONT_LEFT_ID = 14;
    public static final int BACK_LEFT_ID = 3;
    public static final int FRONT_RIGHT_ID = 13;
    public static final int BACK_RIGHT_ID = 1;
    public static final double MAX_MPS = 4.5; // Change to meters per second.
    // Neo RPM = 5676
    // Tank Drive Gear Ratio = 8.45:1
    // Conversion Factor = 0.00197238658777
  }

  public static class FuelConstants {
    public static final int INTAKE_OUTAKE_ROLLER_ID = 2;
    public static final int FEEDER_ROLLER_ID = 4;
    public static final int FEEDER_ROLLER_CURRENT_LIMIT = 60;
    public static final int INTAKE_OUTAKE_ROLLER_CURRENT_LIMIT = 60;
    public static final double INTAKE_OUTAKE_ROLLER_MOTOR_SPEED_SHOOTER = 0.675;
    public static final double INTAKE_OUTAKE_ROLLER_MOTOR_SPEED_INTAKE = 0.35;
    public static final double FEEDER_ROLLER_MOTOR_SPEED_INTAKE = 0.3;
    public static final double FEEDER_ROLLER_MOTOR_SPEED_OUTAKE = -0.65;
  }
}
