
There are two main types of classes that we use on our robot; commands and subsystems.  
The other three classes that we use will be discussed [below](Introduction-to-FRC-Software#Other).
## Main
### Subsystems

Subsystems provide a framework for generic actions. These are typically reading values from [sensors](Sensors) and other inputs, and writing output values to motors and other outputs such as pneumatic cylinders. 

#### Examples
- Drivetrain
    - Reads value of Gyroscope,
    - Writes speed of motors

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

## Other
### Command groups

Command groups are simply a few commands chained to run in series or parallel.



 

For a detailed overview, please see [FRC Java Programing.pdf](FRC_Java_Programming.pdf>)