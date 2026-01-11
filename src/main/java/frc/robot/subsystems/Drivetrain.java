// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Robot;
import frc.robot.RobotContainer;

public class Drivetrain extends SubsystemBase {
  private final TalonFX leftMotor = new TalonFX(0);
  private final TalonFX rightMotor = new TalonFX(1);
  double leftMotorSpeed;
  double rightMotorSpeed;

  /** Creates a new Drivetrain. */
  public Drivetrain() {}

  public void drive (double speed, double turn) {
    leftMotorSpeed = speed + turn;
    rightMotorSpeed = speed - turn;
    leftMotor.set(leftMotorSpeed);
    rightMotor.set(-rightMotorSpeed);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run

  }
}
