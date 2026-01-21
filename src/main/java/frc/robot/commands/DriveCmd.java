// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.


package frc.robot.commands;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.TankDriveSubsystem;
import java.util.function.DoubleSupplier;


/** An example command that uses an example subsystem. */
public class DriveCmd extends Command {
  @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})
  TankDriveSubsystem tankDriveSubsystem = TankDriveSubsystem.getInstance();
  private final DoubleSupplier leftSpd;
  private final DoubleSupplier rightSpd;


  public DriveCmd(TankDriveSubsystem tankDriveSubsystem, DoubleSupplier leftSpd, DoubleSupplier rightSpd) {
    this.tankDriveSubsystem = tankDriveSubsystem;
    this.leftSpd = leftSpd;
    this.rightSpd = rightSpd;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(this.tankDriveSubsystem);
  }


  // Called every time the scheduler runs while the command is scheduled.
  public void execute() {
    double leftSpeed = leftSpd.getAsDouble();
    double rightSpeed = rightSpd.getAsDouble();
    tankDriveSubsystem.TankDrive(leftSpeed, rightSpeed);
  }


  // Returns true when the command should end.
  public boolean isFinished() {
    return false;
  }
}
