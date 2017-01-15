## Welcome to FRC 6201's wiki!
This page details our software both as an archive of past years, and as a set of projects for the current year.

## TOC
* [Tutorials](#Tutorials)
* [Current Projects](#Current Projects)
* [To Do](#To Do)
* [Archive](#Archive)

### [Tutorials](softwaretutorials)
Tutorials for setting up your computer for software development, writing robot code using WPILib, and using git.

### Current Projects

#### [Autonomous Gear Deliver to Lift](SteamGearAutoDeliver)
Our team has decided that we must be able to deliver 1 gear to the lift during the first 15 seconds of the match; this gear is worth 60 points.

#### [Data Logger](Data Logger)
To log details about the robot throughout matches to help diagnose issues.

#### [Possibly Autonomous Gear pickup off of floor.](SteamGearAutoPickup)
If our team decides to enable our robot to pick gears up off the floor, this could help us improve the efficiency of our robot's cycles -- the time it takes to get a gear and deliver it.

## To Do

* Implement an acceleration limit on the robot to reduce brownouts.
This can be done by voltage ramping using the Talon motor controllers, or possibly in software by storing past values for Drivetrain.driveLR() and limiting the output values of the left and right motors to not exceed a parabolic curve.
* Draw and record contours + other visual aids as we auto deliver gears for videos?
   * voice over with, "target acquired", and other video game / movie words?



### Archive

- [History of Software On Our Team - 2016 Stronghold](History%20of%20Team%206201)