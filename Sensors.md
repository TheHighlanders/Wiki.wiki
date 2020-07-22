Sensors are devices that provide feedback when there is change in the environment. A non-robotics example is our eyes. We use our eyes to take in information about the environment around us and use that information to adjust. When we see that something is far away, we move closer. Or when you see that something is going to hit you, you move out of the way. FRC robots have their own type of sensors as well. This page will cover the basics of sensors in FRC.

There are some FRC electronics that are mentioned here. So if you are new to FRC and aren't familiar with the different electronics, it is recommended that you check out the [electronics page](Electrical) first. 

# Basic Terms
When talking about sensors and how they can be used, new terms show up. The follow describes the terms, and their definition. 

### Axes
Axes is the plural of an axis. In a non-robotics definition, an axis is "an imaginary line about which a body rotates". An example of the imaginary line is that the earth revolves on its axis once every 24 hours. In a robotics/math definition, an axis is a fixed reference line for the measurement of coordinates. 
When talking about axes, there are 3 axes typically used for aircraft but they can also be applied to the robot. These axes are: 
* Yaw
* Roll
* Pitch
The photo below is a visual demonstration, created by FRC team 401, showing the three axes. 

![](https://camo.githubusercontent.com/2d9fda441f1b838bc7e682ca1f3a4f7ab46c9e53/687474703a2f2f646f632e616c6465626172616e2e636f6d2f322d312f5f696d616765732f726f6c6c50697463685961772e706e67)
 
# Commonly used FRC Sensors
For robots to take information about their surrounding, they use electronic sensors. There are many different types of sensors that FRC robots use. The ones that are commonly used on our team are described briefly below. 

### Gyroscope
A Gyroscope, or a gyro, is a sensor that measures rate of turn (the angle). They are very useful in FRC because they help with measuring and controlling the robot's direction. Our team have used gyros during autonomous to turn the robot a certain number of degrees in order to place/shoot a game piece. 

For information on the **software** for this sensor, click [here.](https://docs.wpilib.org/en/latest/docs/software/sensors/gyros-software.html#gyroscopes-software)

For information on the **hardware** for this sensor, click [here](https://docs.wpilib.org/en/latest/docs/hardware/sensors/gyros-hardware.html#gyroscopes-hardware)

#### NavX
One type of Gyro that our team have looked into using is the NavX. The NavX is very useful because it has more software and hardware features. There were plans in using the NavX during the 2020 season but it was not used due to lack of time. If you are interested you can learn more about the NavX at their [website](https://pdocs.kauailabs.com/navx-mxp/)

### Accelerometer
An Accelerometer is a sensor that measures acceleration. They also have two different types: single axis and 3-axis. 
A sign axis accelerometer measures acceleration on one dimension. A 3-axis accelerometer measures acceleration in all three dimensions at the same time. Accelerometers can also be used to detect collisions. 

For information on the **software** for this sensor, click [here](https://docs.wpilib.org/en/latest/docs/software/sensors/accelerometers-software.html#accelerometers-software)

For information on the **hardware** for this sensor, click [here](https://docs.wpilib.org/en/latest/docs/hardware/sensors/accelerometers-hardware.html#accelerometers-hardware)

### Ultrasonic 
Ultrasonic sensors are sensors that measure distance to an object using a high-frequency sound that we humans can't hear. If this term sounds familiar to you, that's because Bats use it to find food. However it is used differently in FRC. We use a physical sensor and the sensor is commonly used to measure how close or far something is to the robot.

For information on the **software** for this sensor, click [here](https://docs.wpilib.org/en/latest/docs/software/sensors/sensor-overview-software.html)

For information on the **hardware** for this sensor, click [here](https://docs.wpilib.org/en/latest/docs/hardware/sensors/sensor-overview-hardware.html#sensor-overview-hardware)

### Encoder
An Encoder is a sensor that measures movement, commonly used to track the rotation of wheels. Our team have used them on the drive train's gearboxes to move the robot a certain distance in autonomous. We have also used them on mechanisms. A good example of an encoder being used on a mechanism is on our [2018 robot](https://thehighlanders6201.weebly.com/power-up.html). We set up an encoder to the elevator motor so the elevator had three set height positions. 

For information on the **software** for this sensor, click [here](https://docs.wpilib.org/en/latest/docs/software/sensors/encoders-software.html#encoders-software)

For information on the **hardware** for this sensor, click [here](https://docs.wpilib.org/en/latest/docs/hardware/sensors/encoders-hardware.html#encoders-hardware)

### Digital Inputs
Digital Inputs are any sensor that can be connected to the roboRIO. An example that is commonly used on the team is the Limit Switch. The roboRIO can support 10 digital inputs. Digital inputs only have two states which are "high" and "low". Note that the roboRIO will default any Digital input to "high". 

For information on the **software** for these types of sensors, click [here](https://docs.wpilib.org/en/latest/docs/software/sensors/digital-inputs-software.html#digital-inputs-software)

For information on the **hardware** for these types of sensors, click [here](https://docs.wpilib.org/en/latest/docs/hardware/sensors/digital-inputs-hardware.html#digital-inputs-hardware)

### Cameras
Cameras do count as sensors because we can use them to detect vision targets. We also used them to see and navigate the field during a match. 
