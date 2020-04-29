FRC teams are given a set of electronics that have to be used in order to compete in the competition. However teams can go beyond this list as long as they are FRC legal.There are many different electronics that teams can buy as well, This page provides a simple explanation of the electronics that go on a FRC robot, mainly the ones that are given to teams. This page is also a summary of WPILib's document. For the full documentation, [click here](https://docs.wpilib.org/en/latest/docs/getting-started/getting-started-frc-control-system/control-system-hardware.html)

## Electronics used on a FRC robot
### roboRIO
The roboRIO is the main controller for the robot. When code is deployed on the robot, it is going to the roboRIO. You can think of the roboRIO has a raspberry pi or an Arduino but bigger. 
**roboRIO Guide**: [Can be found here](https://www.ni.com/pdf/manuals/374474a.pdf)

![](https://docs.wpilib.org/en/latest/_images/roborio.png)

(image from [wpilib's doc](https://docs.wpilib.org/en/latest/docs/getting-started/getting-started-frc-control-system/control-system-hardware.html))

### Power Distribution Panel
The Power Distribution Panel (PDP) distributes power from a the robot's battery to the different robot components through circuit breakers and special function fused connections. The PDP also has 12V connectors for the roboRIO, Voltage Regulator Module (VRM) and Pneumatics Control Module (PCM).
**PDP Guide**:[Can be found here](https://www.ctr-electronics.com/downloads/pdf/PDP%20User's%20Guide.pdf)

![](https://docs.wpilib.org/en/latest/_images/power-distribution-panel.png)

(image from [wpilib's doc](https://docs.wpilib.org/en/latest/docs/getting-started/getting-started-frc-control-system/control-system-hardware.html))

### Radio
The radio is used as the robot radio to provide wireless communication functionality to the robot. The radio can be configured as an Access Point for direct connection of a laptop for use at home or for competition use. For more information, check out the page on [Radio Programming](https://docs.wpilib.org/en/latest/docs/getting-started/getting-started-frc-control-system/radio-programming.html#programming-your-radio)

### Circuit Breaker
The circuit breaker is the main robot power switch.It turns the robot off and on. 

![](https://docs.wpilib.org/en/latest/_images/circuit-breaker.png)

(image from [wpilib's doc](https://docs.wpilib.org/en/latest/docs/getting-started/getting-started-frc-control-system/control-system-hardware.html))

### Voltage Regulator Module 
The Voltage Regulator Module (VRM) is a module that is connected by the PDP and is powered by 12 volts. The VRM provided power to the robot radio,and cameras. 
**VRM Guide**:[Can be found here](https://www.ctr-electronics.com/VRM%20User's%20Guide.pdf)

![](https://docs.wpilib.org/en/latest/_images/voltage-regulator-module.png)

(image from [wpilib's doc](https://docs.wpilib.org/en/latest/docs/getting-started/getting-started-frc-control-system/control-system-hardware.html))

### Pneumatics Control Module
The Pneumatics Control Module (PCM) is a device that the inputs and outputs needed to operate pneumatic solenoids and a compressor. The PCM controls the compressor when the robot is enabled and when a solenoid is called in the code. 
The PCM is only needed if you are using pneumatics on your robot. 
**PCM Guide**: [Can be found here](https://www.ctr-electronics.com/downloads/pdf/PCM%20User's%20Guide.pdf)

![](https://docs.wpilib.org/en/latest/_images/pneumatics-control-module.png)

(image from [wpilib's doc](https://docs.wpilib.org/en/latest/docs/getting-started/getting-started-frc-control-system/control-system-hardware.html))

### Motor Controllers
Motor controllers are a device that gets connected to the PDP and the motor to control the motor. There are many different types of motor controllers that will work with the FRC Control system and are FRC legal. The two main motor controllers that the team uses are TalonSRX and Victors. 
#### Talon SRX
The Talon SRX is from Cross The Road Electronics. It can be controlled over the CAN bus or over the PWM interface. the Talon SRX can be take inputs from different sensors such as limit switches, encoders, etc. 
**Talon SRX Guide**: [Can be found here](https://www.ctr-electronics.com/talon-srx.html)

![](https://docs.wpilib.org/en/latest/_images/talonsrx-motor-controller.png)

(image from [wpilib's doc](https://docs.wpilib.org/en/latest/docs/getting-started/getting-started-frc-control-system/control-system-hardware.html))

#### Victors SPX 
Victor SPX is also from is from Cross The Road Electronics. It can also be controlled over the CAN bus or over the PWM interface. 
**Victor SPX Guide**: [Can be found here](https://www.vexrobotics.com/217-9191.html)

![](https://docs.wpilib.org/en/latest/_images/victor-spx-motor-controller.png)

(image from [wpilib's doc](https://docs.wpilib.org/en/latest/docs/getting-started/getting-started-frc-control-system/control-system-hardware.html))
 
## Putting everything together to set up the Control System
To learn more about setting up the electronics, you can read more about it on [WPILib's documentation](https://docs.wpilib.org/en/latest/docs/getting-started/getting-started-frc-control-system/how-to-wire-a-robot.html)


## Best Wiring practices
To learn more about best wiring practices, you can read more about it on [WPILib's documentation](https://docs.wpilib.org/en/latest/docs/hardware/hardware-basics/wiring-best-practices.html)

## Tips and tricks 
* Plan ahead. You can do this by creating mock up electronics with paper and placing them on different spots on the robot.
* Zip ties are super helpful when making wires neat.
* Neat wires mean easy debugging. If neat wiring isn’t possible, labels are key. Labels help you know where everything is and what everything is. Even if near wiring is possible, you should still label things. 
* The status lights on the electronics are your best friend. If something goes wrong, you should be able to check the lights and check to see what they indicate. You can use the [Status Light Reference](https://docs.wpilib.org/en/latest/docs/hardware/hardware-basics/status-lights-ref.html?) to see what the lights mean. This will help you when fixing issues.
* If something is not working, you can use a voltmeters to check input or output voltages to check if components are getting proper power. 


## Resources
askanengineer.125@gmail.com
	
www.andymark.com

www.vexrobotics.com

www.digikey.com
