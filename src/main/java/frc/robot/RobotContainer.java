// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.


package frc.robot;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.DriveCmd;
import frc.robot.commands.DriveStraightCmd;
import frc.robot.commands.IntakeCmd;
import frc.robot.commands.OutakeCmd;
import frc.robot.commands.EjectCmd;
import frc.robot.subsystems.FuelSubsystem;
import frc.robot.subsystems.TankDriveSubsystem;


public class RobotContainer {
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


  private void configureBindings() {
    m_tankDriveSubsystem.setDefaultCommand(new DriveCmd(m_tankDriveSubsystem, () -> -m_driverController.getLeftY(), () -> -m_driverController.getRightY()));
    m_driverController.leftTrigger().and(m_driverController.rightTrigger()).whileTrue(new DriveStraightCmd(m_tankDriveSubsystem, ()-> -m_driverController.getRightY()));

    // While the left bumper on operator controller is held, intake Fuel
    m_driverController.leftBumper().whileTrue(new IntakeCmd(m_fuelSubsystem));

    // While the right bumper on the operator controller is held launch balls towards the back of the bot. When the button is released, stop.
    m_driverController.rightBumper().whileTrue(new OutakeCmd(m_fuelSubsystem));

    // While the A button is held on the operator controller, eject fuel back out the intake.
    m_driverController.a().whileTrue(new EjectCmd(m_fuelSubsystem));
  }
}
