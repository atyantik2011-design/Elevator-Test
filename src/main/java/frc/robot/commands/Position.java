// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.RobotContainer;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class Position extends Command {
  private boolean finish = false;
  private boolean sign = true;
  /** Creates a new Position. */
  public Position() {
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(RobotContainer.m_elevator);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    if(sign){
        RobotContainer.m_elevator.elevatorPosition(-10);
        sign = false;
    }else{
        RobotContainer.m_elevator.elevatorPosition(0);
        sign = true;
    }

  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {}

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return finish;
  }
}
