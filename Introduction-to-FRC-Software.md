
There are two main types of classes that we use on our robot; commands and subsystems.  
The other classes that we use on our robot will be discussed [below](Introduction-to-FRC-Software#other-classes).

## Table of Contents
* [Introduction](#main-classes)
* [Other Resources](#other-resources)

## Main Classes
### Subsystems

Subsystems provide a framework for generic actions. These are typically reading values from [sensors](Sensors) and other inputs, and writing output values to motors and other outputs such as pneumatic cylinders. 

#### Examples
- Drivetrain
    - Reads value of Gyroscope,
    - Writes speed of motors
        - Depending on the type of drive train this subsystem may need to calculate each motor speed from given target rotational and translational velocities. The important thing to remember is that the subsystem is not making the choices it is only executing them.

- Rollers
    - Sets speed of rollers

### Commands

Commands are where all of the logic happens.

When the robot first runs a command it executes the code in the initialize() method.

It then runs execute() method of the command roughly every 20ms.
This is where the logic of the command is.

After running the execute() method, the robot runs the isFinished() method.
If this returns true, the robot runs the end() method and does not re-run the execute() method.

#### [Example Command](DriveTimeCmd.java)

## Other-Classes
*The following is an incomplete list. We also use classes for our [Data Logger](Data Logger) project.* 

Along with subsystems, and commands, we also use:

* Robot class
* OI class 
* RobotMap class
* Command Groups

### Robot class

Of all the software that we write, this class will be called first. It is used to construct objects for each of the subsystems, initialize the robot for each part of the game (auto, teleop, disabled, test, etc.), and call the commands that should be running every ~20ms.

### OI class

This class stands for Operator Interface. It is how we get the state of the joysticks which are attached to the [DriverStation](DriverStation). This class can also be used to start commands when certain events happen on buttons:

* When pressed,
* While pressed,
* When released,
* Etc. (I don't remember them all.)


### RobotMap class

This class should be used to store constants for the subsystems that relate to the physical wiring of the robot. 

Currently we are also using this class for other data that changes throughout the match, and for data not relating to the physical wiring of our robot.
We should try and clean up our old code to fix this. Talk to David if you are interested in working on this.

#### Ex. 

We currently are controlling our motors using PWM. For each of our 5 motor controllers, we have to tell our software which of the ports on the roboRIO they are plugged into. 


### Command groups

Command groups are simply a few commands chained to run in series or parallel.



 ## Other Resources

* For a detailed overview of WPILIb please see [FRC Java Programing.pdf](FRC_Java_Programming.pdf)
* For referencing wpilib API please see the [WPILib JavaDocs](http://first.wpi.edu/FRC/roborio/release/docs/java/)
* For referencing java API please see the [Java SE 8 JavaDocs](http://docs.oracle.com/javase/8/docs/api/index.html)
* If you have any questions about anything feel free to contact David any time at david.matthews@mosaicsystems.com