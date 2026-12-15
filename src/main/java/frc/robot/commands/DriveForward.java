// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveTrainSubsystem;

public class DriveForward extends Command {
  private final Timer timer = new Timer();
  private final DriveTrainSubsystem driveTrainSubsystem;

  public DriveForward(DriveTrainSubsystem driveTrainSubsystem) {
    // Declare subsystem dependencies.
    this.driveTrainSubsystem = driveTrainSubsystem;
    addRequirements(driveTrainSubsystem);
  }

  @Override
  public void initialize() {
    timer.restart();
    System.out.println("Autonomous started");
  }

  @Override
  public void execute() {
    driveTrainSubsystem.tankDrive(0.5, 0.5);
  }

  @Override
  public void end(boolean interrupted) {
    driveTrainSubsystem.tankDrive(0, 0);
    timer.stop();
  }

  @Override
  public boolean isFinished() {
    return timer.hasElapsed(5.0);
  }
}
