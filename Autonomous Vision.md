# Vision for gameplay // Email dmatthewsshs@gmail.com if you want to work on this

For the past 4+ yrs, FRC has had [retroreflective](https://www.github.com/SHSSRobotics/Wiki/wiki/Retoreflective) vision targets.

There are two abstract elements of this project; reliably finding the target from a video feed, and determining how the robot should react to this information.
## Possible objectives for finding the target. // listed in no particular order.
### Local computation during Auto part
- We want this piece of software to be as efficient as possible because during autonomous communications are limited.
Likely this software will run on a raspberry Pi, but other small computation machines do exist (Ex. Intel NUC).
### Please refer to picking up game pieces:

- If we can identify the game pieces then we can autonomously pick them up.
- This could greatly improve our efficiency.
In FRC 2016, we often struggled to pick up balls; missing aligning them which caused us to waste valuable time during the matches.

## Possible objectives for reacting to this information // listed from easiest to hardest.
### Picking up game pieces
- FRC 2016 had balls on the field. If we could pick them up reliably and efficiently then we would have more time to traverse obstacles and score.
- Keep in mind that because FRC 2016 had balls it is not very likely that FRC 2017 will have them too, but this would still be a cool exercise that is easier than driving to a low goal and scoring
### Throwing a projectile
Two main ideas of how to use the data from the camera;

- Aim a shooter and fire the projectile at the target.
- Autonomously drive the robot to a better place to fire the projectile to the target.
- Autonomously drive the robot to a fixed place to shoot the projectile in a constant manner. 

### Autonomously driving the robot during auto mode.

- During FRC 2016 one could score balls in the low or high goals. The high goals were the only ones with Retro-reflective tape, but our robot was only able to score in the low goals. Imagine that we already have piece of software that can identify the high goals. Knowing the position of the target, it's height and width, how can we drive so that the target is directly above us?
