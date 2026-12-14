package frc.robot;

public final class Constants {
  public static final class DriveConstants {
    // CAN IDs for the 4 Talon FX motors
    public static final int rightFrontMotorID = 0;
    public static final int rightBackMotorID = 1;
    public static final int leftFrontMotorID = 2;
    public static final int leftBackMotorID = 3;

    // Caps top speed at 50% for safe testing
    public static final double kMaxSpeedMultiplier = 0.5;
  }

  public static final class OperatorConstants {
    // USB port number for the driver's Xbox controller
    public static final int kDriverControllerPort = 0;
    // Ignores tiny accidental thumbstick drift under 5%
    public static final double kDeadband = 0.05;
  }
}
