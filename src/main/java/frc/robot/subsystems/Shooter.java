// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;
import edu.wpi.first.wpilibj.AnalogInput;
import edu.wpi.first.wpilibj.DigitalInput;

public class Shooter extends SubsystemBase {
  /** Creates a new Shooter. */
  private final TalonFX leftMotor = new TalonFX(0);
  private final TalonFX rightMotor = new TalonFX(1);
  private AddressableLED led1 = new AddressableLED(1);
  private AddressableLEDBuffer ledBuffer = new AddressableLEDBuffer(67);
  private DigitalInput sensor1 = new DigitalInput(0);
  private int runCount = 100;
  private static Drivetrain drivetrain = new Drivetrain();

  public Shooter() {
    led1.start();
    if (sensor1.get() == true) {
      runCount = 0;
    }

    else {
      runCount = 100;
    }
  }

  @Override
  public void periodic() {
    if (runCount < 25) {
      drivetrain.drive(RobotContainer.getDriveSpeed(), RobotContainer.getTurnSpeed());
      runCount++;
      for (int i = 0; i < ledBuffer.getLength(); i++) {
        ledBuffer.setRGB(i, 0, 255, 0);
      }
    }

    else {
      drivetrain.drive(0, 0);
      for (int i = 0; i < ledBuffer.getLength(); i++) {
        ledBuffer.setRGB(i, 255, 0, 0);
      }
    }
    // This method will be called once per scheduler run
  }
}
