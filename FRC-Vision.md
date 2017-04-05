# FRC Vision

## Table of Contents
* [Introduction](#introduction)
* [Opencv](#opencv)
    * [Python Documentation](#python-tutorials-and-documentation)
    * [Python installation](#python-installations)

- - - 

## Introduction

Click [here](2017Autonomous) to read about our 2017 Steamworks what our autonomous software does and how it works 

## The below is outdated, and needs work to improvement
* limitations of vision
* merging vision with other sensors // sensor fusion
* remove robot navigation, make own page; vision only for positioning
* add page on motion control. Even if we are not yet using fancy functions, they are important to know about


There are two parts to computer vision in FRC:

1. Finding the targets
2. Aiming robot

### Finding Targets

[Retroflection](Retroflection) makes this fairly easy.
Here is a [video](https://www.youtube.com/watch?v=ZNIlhVzC-4g) by FRC 1261 showing an approach. 

See [opencv](#opencv) to start working with computer vision.

### Aiming Robot
Click [here](2017Autonomous) to read about our 2017 Steamworks auto code. 

Once we know where the target is within our video feed, we need move the robot to interact with the playing field.
This can either be done by aiming a shooter to fire a projectile at at target, or by moving the robot so that it can fire a projectile in a consistent manner.

In FRC Steamworks, we will be positioning a gear on a spike with this data. This will either be done by a combination of driving the robot, and possibly fine tuning by moving a gear deliver subsystem. Current designs [here](SteamGearDeposition)

## Opencv

openCV is an open source computer vision library.

To use opencv, you probably will want to use Python or C++. Java does not have a way to easily display images to the screen. This is essential for debugging.

### Python Tutorials and documentation
* [docs.opencv.org](http://docs.opencv.org/3.0-beta/doc/py_tutorials/py_tutorials.html)


### Python installations

* [Ubuntu 16.04](http://www.pyimagesearch.com/2016/10/24/ubuntu-16-04-how-to-install-opencv/) // This has been tested and works
* [macOS](http://www.pyimagesearch.com/2015/06/15/install-opencv-3-0-and-python-2-7-on-osx/) // Untested
* [Windows](http://docs.opencv.org/3.0-beta/doc/py_tutorials/py_setup/py_setup_in_windows/py_setup_in_windows.html#install-opencv-python-in-windows) // Untested