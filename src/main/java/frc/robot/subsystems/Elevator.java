// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
public class Elevator extends SubsystemBase {

  TalonFXConfiguration configs = new TalonFXConfiguration();
  TalonFX motor = new TalonFX(1);
  double taget;
  /** Creates a new Elevator. */
  public Elevator() {
    var slot0config = configs.Slot0;
    var magicmotionconfig = configs.MotionMagic;
    configs.Slot0.kP = 3;
    configs.Slot0.kI = 0;
    configs.Slot0.kD = 0; 
  }


  public void moveElevator(double speed) {
    motor.setControl(new DutyCycleOut(speed));
  }

  public void elevatorPosition(double target) {
    taget = target;
    motor.setControl(new MotionMagicVoltage(target));
    }
  public double getPos() {
    return taget;
  }
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    SmartDashboard.putNumber("Position", getPos());
  }
}
