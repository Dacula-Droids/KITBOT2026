// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.


package frc.robot.commands;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.TankDriveSubsystem;
import java.util.function.DoubleSupplier;


/** An example command that uses an example subsystem. */
public class DriveStraightCmd extends Command {
  @SuppressWarnings({"PMD.UnusedPrivateField", "PMD.SingularField"})
  TankDriveSubsystem tankDriveSubsystem = TankDriveSubsystem.getInstance();
  private final DoubleSupplier rSpd;


  public DriveStraightCmd(TankDriveSubsystem tankDriveSubsystem, DoubleSupplier rSpd) {
    this.tankDriveSubsystem = tankDriveSubsystem;
    this.rSpd = rSpd;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(this.tankDriveSubsystem);
  }


  // Called every time the scheduler runs while the command is scheduled.
  public void execute() {
    double rSpeed = rSpd.getAsDouble();
    tankDriveSubsystem.TankDrive(rSpeed, rSpeed);
  }


  // Returns true when the command should end.
  public boolean isFinished() {
    return false;
  }
}