# A Proposal for creating a Learning bot.

## Introduction
Traditionally FRC robots are almost always over 50 lbs and often around 120 when the bumpers and battery are installed. These robots are an essential part of FRC; their size enables them to work with human sizes game pieces such as soccer balls, dodge balls, whiffle balls, and swimming inner tubes. For learning in both software and hardware, we often do not need robots of this size. This form factor poses many challenges. Their high weight means that they require at least 2 people to lift and sometimes up to 4. Their large size means that they require large spaces to test. They require a large amount of power --  often pulling 500 Watts -- which quickly drains batteries. This proposal details creating a Learning Bot that weighs under 50 lbs, and is roughly a square where each side is ~15-25".


## Details

There are a few different designs that we could go with; Roomba, or mini FRC robot.

### Roomba
#### Pros
* Drivetrain is prebuilt
* Already comes with sensors and motors which can be controlled
* lightweight and small but large enough to hold roborio, VRM, PDP, a pi, and a Jetson TX1 if stacked.
* We have an old one that was donated alone with 2 scooba(another irobot product)

#### Cons
* not large enough for testing very many mechanical devices such as a projectile launcher
* drives differently than the FRC Robot which will increase the energy spent porting what is learned here to the other robot
* we have to learn and create a way to have the roboRIO communicate and control the Roomba

### Mini Bot
#### Pros
* Will be very similar to FRC Robot so porting software will require minimal work.
* large enough to support and test mechanical devices such as a projectile launcher
* we are familiar with the entire system
* will be good practice for us building FRC robots

#### Cons
* More expensive in money and build time
    * requires motors, gearboxes, wheels, frame, motor controllers

## Parts

### Common to both devices
* roboRIO // $435
* PDP (measure current) // $200
* 10-15v battery // we have some lead acid. although we may choose to use Li-ion for this because they are more energy dense.
* Wireless access point // We have one from last years robot because they gave us a new one this year
