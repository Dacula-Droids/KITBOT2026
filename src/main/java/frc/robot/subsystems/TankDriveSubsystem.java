// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of.
// the WPILib BSD license file in the root directory of this project.


package frc.robot.subsystems;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.ResetMode;
import com.revrobotics.PersistMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import frc.robot.Constants;


public class TankDriveSubsystem extends SubsystemBase {


  public static TankDriveSubsystem INSTANCE;


  public static TankDriveSubsystem getInstance(){
    if(INSTANCE == null){
      INSTANCE = new TankDriveSubsystem();
    }
      return INSTANCE;
  }
 
    // Set up the 4 motors. (Change if it isn't brushed.)
    private SparkMax frontLeft = new SparkMax(Constants.DriveConstants.FRONT_LEFT_ID, MotorType.kBrushless);
    private SparkMax backLeft = new SparkMax(Constants.DriveConstants.BACK_LEFT_ID, MotorType.kBrushless);
    private SparkMax frontRight = new SparkMax(Constants.DriveConstants.FRONT_RIGHT_ID, MotorType.kBrushless);
    private SparkMax backRight = new SparkMax(Constants.DriveConstants.BACK_RIGHT_ID, MotorType.kBrushless);

    // Set up the differential drive.
    private DifferentialDrive tankDrive = new DifferentialDrive(frontLeft, frontRight);

  // Configures the motors.
  public TankDriveSubsystem() {
    configureMotors();
    tankDrive.setDeadband(0.05);
  }


  private void configureMotors() {
    SparkMaxConfig frontRightConfig = new SparkMaxConfig();
    SparkMaxConfig frontLeftConfig = new SparkMaxConfig();
    SparkMaxConfig backRightConfig = new SparkMaxConfig();
    SparkMaxConfig backLeftConfig = new SparkMaxConfig();
 
    frontRightConfig.inverted(true).idleMode(IdleMode.kBrake);
    frontLeftConfig.inverted(false).idleMode(IdleMode.kBrake);


    frontRightConfig.closedLoopRampRate(0.3);
    frontLeftConfig.closedLoopRampRate(0.3);


    frontRightConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder).pid(0.00009,0,0).outputRange(-0.1,0.25);
    frontLeftConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder).pid(0.00009,0,0).outputRange(-0.1, 0.25);


    backRightConfig.follow(frontRight);
    backLeftConfig.follow(frontLeft);

    frontRightConfig.encoder.velocityConversionFactor(0.00197238658777);
    frontLeftConfig.encoder.velocityConversionFactor(0.00197238658777);
    backRightConfig.encoder.velocityConversionFactor(0.00197238658777);
    backLeftConfig.encoder.velocityConversionFactor(0.00197238658777);

    frontLeft.configure(frontLeftConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    frontRight.configure(frontRightConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
   
    backLeft.configure(backLeftConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    backRight.configure(backRightConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  // Applies the speed.
  public void TankDrive(double leftSpeed, double rightSpeed) {
    tankDrive.tankDrive(leftSpeed*0.5, rightSpeed*0.5);
  }

  public void hello(){

  }
   public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
        });
  }
}