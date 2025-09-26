// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.subsystems.ExampleSubsystem;
import frc.robot.subsystems.driveSub;
import frc.robot.subsystems.shooterSubsytem;
import frc.robot.commands.shooterCommand;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import frc.robot.commands.intakeCommand;
import frc.robot.subsystems.intakeSubsytem;

public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  private final ExampleSubsystem m_exampleSubsystem = new ExampleSubsystem();
  private final XboxController controller = new XboxController(OperatorConstants.kDriverControllerPort);
  private final intakeSubsytem intake = new intakeSubsytem();
  private final shooterSubsytem shooter = new shooterSubsytem();
  private final driveSub drive = new driveSub();
  public RobotContainer() {
    drive.setDefaultCommand(new RunCommand(()-> drive.arcadeDrive(controller.getRawAxis(OperatorConstants.kRightY), controller.getRawAxis(OperatorConstants.kLeftX)) ,drive));
    configureBindings();
  }

  private void configureBindings() {
    while(controller.getAButtonPressed() == true){
      new intakeCommand(intake, 0.5);
    }
    while(controller.getAButtonPressed() == false){
      new intakeCommand(intake, 0.0);
    }

    while(controller.getBButtonPressed() == true){
      new shooterCommand(shooter, 0.5);
    }
    while(controller.getBButtonPressed() == false){
      new shooterCommand(shooter, 0.0);
    }
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    // An example command will be run in autonomous
    return Autos.exampleAuto(m_exampleSubsystem);
  }
}
