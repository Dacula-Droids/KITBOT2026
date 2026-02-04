// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.commands.DriveCmd;
import frc.robot.commands.DriveStraightCmd;
import frc.robot.commands.ExampleCommand;
import frc.robot.commands.IntakeCmd;
import frc.robot.commands.OutakeCmd;

import frc.robot.subsystems.FuelSubsystem;
import frc.robot.subsystems.TankDriveSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
// Test Commit
public class RobotContainer {
  // The robot's subsystems and commands are defined here...
 // The robot's subsystems and commands are defined here...
  private TankDriveSubsystem m_tankDriveSubsystem = TankDriveSubsystem.getInstance();
  private FuelSubsystem m_fuelSubsystem = FuelSubsystem.getInstance();

  // Replace with CommandPS4Controller or CommandJoystick if needed
  private CommandXboxController m_driverController = new CommandXboxController(OperatorConstants.DRIVER_CONTROLLER_PORT);
  
  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the trigger bindings
    configureBindings();
  }
  /**
   * Use this method to define your trigger->command mappings. Triggers can be created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
   * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  private void configureBindings() {
    m_tankDriveSubsystem.setDefaultCommand(new DriveCmd(m_tankDriveSubsystem, () -> -m_driverController.getLeftY(), () -> -m_driverController.getRightY()));
    m_driverController.leftTrigger().and(m_driverController.rightTrigger()).whileTrue(new DriveStraightCmd(m_tankDriveSubsystem, ()-> -m_driverController.getRightY()));

    // While the left bumper on operator controller is held, intake Fuel
    m_driverController.leftBumper().whileTrue(new IntakeCmd(m_fuelSubsystem));

    // While the right bumper on the operator controller is held launch balls towards the back of the bot. When the button is released, stop.
    m_driverController.rightBumper().whileTrue(new OutakeCmd(m_fuelSubsystem));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */

}
