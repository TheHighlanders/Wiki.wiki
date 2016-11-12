package org.usfirst.frc.team6201.robot.commands;

import org.usfirst.frc.team6201.robot.Robot;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.command.Command;

/**
 * A command to drive the robot foward for t seconds. 
 *@author David Matthews
 */
public class DriveTimeCmd extends Command {
  
  // how long have we been driving?
  private Timer timer = new Timer ();
  
  // how long do we want to drive?
  private double drivingTime;
  
  // have we driven long enough?
  priate boolean areWeDone = false;
  
  // constructor. Stores how long we want to drive for later use
  // requires(Robot.dt) will be discussed in "Introduction to FRC Software"
  public DriveTimeCmd(double drivingTime) {
    this.drivingTime = drivingTime;
    requires(Robot.dt);
  }

  // run when the robot first runs this command.
  // This starts the timer so we can track how long we have been driving.
  protected void initialize() {
    //we start driving
    timer.start ();
  }

  // This method is run about every 20ms.
  // If we have not driven long enough, we refresh the timeout on motor saftey.
  // else we set areWeDone to true, and when isFinished() is run, the command will stop the robot.
  //
  // Note: When a speed to a motor is set, it will stay at that speed until it is told to change it,
  // or until a timeout of about 100ms elapses, if motor saftey is enabled.
  // Motor saftey is designed to protect people working near the robot by disabling the motors if the robot software freezes up.
  protected void execute() {
    if (timer.get() < drivingTime) {
      Robot.dt.driveLR(0.5, 0.5);
    }
    else {
      areWeDone = true;
    }
  }
  
  // called right after execute about every 20ms. 
  // if areWeDone is true, then the robot calls end() and stops calling execute.
  protected boolean isFinished() {
      return areWeDone;
  }

  // called after isFinished() returns true.
  // Used to cleanup things for running the command again or for another command to run.
  protected void end() {
    Robot.dt.stop();
  }

  // called if the command is abruptly told to stop.
  // This could occur if the robot crashes or if E-Stop is triggered.
  protected void interrupted() {
    this.end();
  }
}
