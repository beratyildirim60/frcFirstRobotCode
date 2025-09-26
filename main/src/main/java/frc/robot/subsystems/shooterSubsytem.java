// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.shooterConstants;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class shooterSubsytem extends SubsystemBase {
  private final SparkMax motor1 = new SparkMax(shooterConstants.shooterNeo1, MotorType.kBrushless);
  private final SparkMax motor2 = new SparkMax(shooterConstants.shooterNeo2, MotorType.kBrushless);
  public shooterSubsytem() {}

  public void shooterSpeed(Double spd){
    motor1.set(spd);
    motor2.set(-spd);
  }
  
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
