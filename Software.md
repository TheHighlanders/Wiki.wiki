## Welcome to FRC 6201's wiki!
This page details our software both as an archive of past years, and as a set of projects for the current year.

## TOC
* [Tutorials](#tutorials)
* [Current Projects](#current-projects)
* [To Do](#to-do)
* [Archive](#archive)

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
### Agenda for next meeting and beyond 
#### Adriana 

* Confirm that Adriana's python opencv vision code has the right capHeight and capWidth; Probable that cap.get(3) and cap.get(4) are backwards. Observed >1 values from UDP packets recorded from WireShark
* outline the identified target
    * draw a rectangle around each bounding rectangle (cntA and cntB)
    * draw a circle at the calculated position of the lift pin
* experimentally determine what the threshold for the target should be to minimize false positives.
* setup Jetson tx1 with python opencv  (investigate CUDA core acceleration in python?) if too slow, install opencv c++ and port python code to c++

#### Baxter
* for initialROBOT merge CompetitionReady into dataLoggerDavid, confirm still works, merge CompetitionReady again into dataLoggerDavid if changes occurred jump back to the testing, else merge dataLoggerDavid into CompetitionReady
    * have the main contributor of the Data Logger help test (David)

* init RustyComms.  *Do the previous step first*
    * make a new drivetrain
    * port dataLogger
    * migrate AutoGearDelivery
* TestCode/AutoGearDeliver
    * Work with David to make this easy to read and use for debugging; not a muddied mess.
* Use results from TestCode/AutoGearDelivery and improvements to update the package in the robot code

### Daniel
* TestCode/AutoGearDeliver
    * Work with David to make this easy to read and use for debugging; not a muddied mess.

* Draw and record contours + other visual aids as we auto deliver gears
    * To show Axis what we are doing with their cameras. Thanks Axis!

* Possibly overlay a video feed at the driver station with visual aids to help the driver line up the gears for the lift if they need to manually deliver them

* Implement an acceleration limit on the robot to reduce brownouts.
    * Will be done using a voltage ramp on CAN Talon
    * Possibly also use a current limit?

### un-assigned projects/ tasks OR needs more electronics that we don't have.

* Intentionally create a CTREE CAN timeout exception (name not exactly correct), and then attempt to prevent it.
    * Before doing the below, ask our safety captain if this is safe.
    * maybe this is because a wire is loose; to test, unplug the PDP from CAN while robot is on?
    
* implement updating of data logger state throughout the rest of the robot code (1 liners everywhere)

* Interpret logged data and convert to images for analysis

* Possibly use Tableau

* Add queueing support for state messages so that we don't miss any

* Test DriveTimeCmdDavid and merge into CompetitionReady when it works

* Set up Raspberry Pi to auto start/stop data logging at beginning/end of matches

* Set 3-slider to be a gain on the sensitivity of the joystick


### Archive

- [History of Software On Our Team - 2016 Stronghold](History%20of%20Team%206201)