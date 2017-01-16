Gear delivery can be broken down into two steps;
* [Target identification](#target-detection)
* [Robot motion](#robot-motion)



## Target detection

See our [RustyCommsVision](https://github.com/TheHighlanders/RustyCommsVision) for details about our implementation so far.

Target detection can be done a few different ways; we will be doing this using contour based analysis. To begin, we want to do some pre-processing on the source image to mostly isolate the target, remove small noise errors, and human placement errors.

We now can hunt for an analyze contours in the image at a higher level. The gear lift target consists of two pieces of retro-reflective tape seen below.

![Steamworks Gear Lift Target](SteamGearTarget.png)

## Robot motion


## Vision

My idea for placing a gear on the hook during autonomous is similar to what you see in video games. In video games, there is a circle that helps you aim at your target so you can shoot it. I was thinking that instead of a circle we could have two digital red boxes that are the same size and distance apart as the two pieces of reflective tape. These digital red boxes can help the robot figure out how far it needs to go in order for it to be at the hook. If the robot is too far away, it will see that the tape isn't the same size as the digital red box. Which means it needs to move forward. As the robot moves towards the tape, it will see the reflective tape getting bigger and closer to the size of the digital red boxes. When the two digital boxes and the two pieces of tape are the same size and line up, the robot will know it is at the hook and place the gear. We can also use something else like a sensor to tell the robot that it is near the hook and it can place the gear.

(I will add a photo to describe what I am taking about later)