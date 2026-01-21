// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class FuelSubsystem extends SubsystemBase {
  private final SparkMax intakeOutakeRoller = new SparkMax(Constants.FuelConstants.INTAKE_OUTAKE_ROLLER_ID, MotorType.kBrushless);
  private final SparkMax feederRoller = new SparkMax(Constants.FuelConstants.FEEDER_ROLLER_ID, MotorType.kBrushless);

  public static FuelSubsystem INSTANCE;


  public static FuelSubsystem getInstance(){
    if(INSTANCE == null){
      INSTANCE = new FuelSubsystem();
    }
      return INSTANCE;
  }

  public FuelSubsystem() {
    configureMotors();
  }

  // If something is going the wrong way, try inverting it.
  void configureMotors() {
    SparkMaxConfig feederRollerConfig = new SparkMaxConfig();
    feederRollerConfig.smartCurrentLimit(Constants.FuelConstants.FEEDER_ROLLER_CURRENT_LIMIT);
    feederRoller.configure(feederRollerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    SparkMaxConfig intakeOutakeRollerConfig = new SparkMaxConfig();
    intakeOutakeRollerConfig.smartCurrentLimit(Constants.FuelConstants.INTAKE_OUTAKE_ROLLER_CURRENT_LIMIT);
    intakeOutakeRoller.configure(intakeOutakeRollerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  public void startIntake() {
    intakeOutakeRoller.set(Constants.FuelConstants.INTAKE_OUTAKE_ROLLER_MOTOR_SPEED);
    feederRoller.set(Constants.FuelConstants.FEEDER_ROLLER_MOTOR_SPEED_INTAKE);
  }

  public void stopAll() {
    intakeOutakeRoller.set(0);
    feederRoller.set(0);
  }

  public void startOutake() {
    intakeOutakeRoller.set(Constants.FuelConstants.INTAKE_OUTAKE_ROLLER_MOTOR_SPEED);
    feederRoller.set(Constants.FuelConstants.FEEDER_ROLLER_MOTOR_SPEED_OUTAKE);
  }

  public void startEjection() {
    intakeOutakeRoller.set(-1 * Constants.FuelConstants.INTAKE_OUTAKE_ROLLER_MOTOR_SPEED);
    feederRoller.set(-1 * Constants.FuelConstants.FEEDER_ROLLER_MOTOR_SPEED_OUTAKE);
  }
}
