// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;
import frc.robot.Constants;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeSubsystem extends SubsystemBase {
  /** Creates a new IntakeSubsystem. */
  private TalonFX m_IntakeMotor1;
  private TalonFX m_IntakeMotor2;
  public IntakeSubsystem() {
    m_IntakeMotor1 = new TalonFX(Constants.IntakeConstants.k_IntakeMotor1);
    m_IntakeMotor2 = new TalonFX(Constants.IntakeConstants.k_IntakeMotor2);
  
  }
public void spinRobotMotor(){
    m_IntakeMotor1.setVoltage(4);
  }
public void MoveRobot(double speed){
  m_IntakeMotor1.setVoltage(speed * 4);
}
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
