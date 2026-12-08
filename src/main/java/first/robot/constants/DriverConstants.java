// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

//Shows the path of where thsi file currently is
// Lets it know the location
package first.robot.constants;

import org.wpilib.hardware.bus.CANPort;

public final class DriverConstants {
  // Overall use - which systemcore can port the drive motors use
  // public - accesible everywhere
  // static - a method that belongs to the entire class
  // final - Can't be changed
  // CANPort - from the WPLIB library lets it know we are using that specific electronic
  // CAN_BUS - is the variable could have been anything but capatilize it
  public static final CANPort CAN_BUS = CANPort.CAN_S0;

  // CAN IDS: drivetrain uses the 20s
  public static final int LEFT_LEAD_CAN_ID = 20;
  public static final int LEFT_FOLLOW_CAN_ID = 21;
  public static final int RIGHT_LEAD_CAN_ID = 22;
  public static final int RIGHT_FOLLOW_CAN_ID = 23;

  //Protects the mtors (amps)
  public static final int CURRENT_LIMIT_AMPS = 60;

  // Measurements: inches on the robot, meters in code
  public static final double INCHES_TO_METERS = 0.254;
  public static final double GEAR_RATIO = 8.4;
  public static final double WHEEL_DIAMETTER_INCHES = 6.0;
  public static final double WHEEL_DIAMETER_METERS = WHEEL_DIAMETTER_INCHES  * INCHES_TO_METERS;
  public static final double TRACK_WIDTH_METERS = 23.0 * INCHES_TO_METERS;
  public static final double TRACK_WIDTH_INCHES = 23.0 * INCHES_TO_METERS;

  // Full stick = 70% power while we learn
  public static final double SPEED_SCALE = 0.7; 
 

  
}
