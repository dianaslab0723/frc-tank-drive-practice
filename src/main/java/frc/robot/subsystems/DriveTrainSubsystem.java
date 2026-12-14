// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.configs.MotorOutputConfigs;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import java.util.function.DoubleConsumer; //added to avoid overload in differential drive initialization

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DriveTrainSubsystem extends SubsystemBase {
    private final DifferentialDrive drive;
    private final TalonFX rightFrontMotor = new TalonFX(0);
    private final TalonFX rightBackMotor = new TalonFX(1);
    private final TalonFX leftFrontMotor = new TalonFX(2);
    private final TalonFX leftBackMotor = new TalonFX(3);

    public DriveTrainSubsystem() {
        MotorOutputConfigs leftConfigs = new MotorOutputConfigs();
        MotorOutputConfigs rightConfigs = new MotorOutputConfigs(); // Set motor output configurations
        leftConfigs.NeutralMode = NeutralModeValue.Brake;
        rightConfigs.NeutralMode = NeutralModeValue.Brake; // Set neutral modes
        rightConfigs.Inverted = InvertedValue.Clockwise_Positive; // Set motor inversions
        leftBackMotor.getConfigurator().apply(leftConfigs);
        leftFrontMotor.getConfigurator().apply(leftConfigs);
        rightBackMotor.getConfigurator().apply(rightConfigs);
        rightFrontMotor.getConfigurator().apply(rightConfigs);// Apply configurations to motors
        leftBackMotor.setControl(new Follower(leftFrontMotor.getDeviceID(), MotorAlignmentValue.Aligned));
        rightBackMotor.setControl(new Follower(rightFrontMotor.getDeviceID(), MotorAlignmentValue.Aligned)); // Configure
                                                                                                             // back
                                                                                                             // motors
                                                                                                             // as
                                                                                                             // followers
        drive = new DifferentialDrive(
                (DoubleConsumer) leftFrontMotor::set, // Initialize DifferentialDrive
                (DoubleConsumer) rightFrontMotor::set // Double Consumer: functional interface that accepts a double and
                                                      // returns nothing (void)
        );
    }

    public void tankDrive(double leftSpeed, double rightSpeed) {

        drive.tankDrive(leftSpeed, rightSpeed);

    }
}