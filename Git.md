# Git
## Introduction

When we first formed our team many people advised us to use git.
During the Stronghold season, we did our best to use git and in doing so we discovered some of its values.
After the season ended, I was able to talk to a software engineer who works on robots that create some of the chips in our computers.
They helped me to outline what a workflow with git looks like, and emphasized how git is more than just a tool for keeping track of a history, it is mainly a tool for working together.
Git allows teams to work in parallel on projects related to each other, and merge these sub-projects together into larger projects.

We have already seen the value of git's ability to quickly revert back to previous versions of software.
During the Stronghold season at our UMASS Dartmouth competition, our robot's cameras broke, causing our robot to be unable to boot up.
Git was the tool that enabled us to bring our robot back to life relatively quickly. 

We have not yet seen the value of git for parallel workflows.
This aspect of git will be equally important to us this season.
Try out this nice [online git tutorial with visualization](http://learngitbranching.js.org) to learn basic and advanced git usage.

The way git tackles parallel development of software can be most easily seen through how it stores data. 


# *Below is currently underdevelopment: It may not be very readable.*
### git's storeage of data
 

## How git works

Git is a distributed version control tool, developed for the development of the linux kernel -- the underlying software of all Linux operating systems.

There are two types of git repositories; ones with a workspace, and ones without.
Every git repository contains a .git folder that has a complete record of all commits in the repository. This means that there is no central server. 
At first this may seem like this will cause problems with syncing, but that is not an issue, and the distributed model has many other benefits.

### Bare git repositories

A bare git repository is one without a workspace. These are typically remote repositories -- repositories that are mainly used for syncing other git repositories. 

#### Examples include:

- www.github.com
- www.bitbucket.org

We currently use github.com as one of our remote repositories.

### Git repositories with workspaces

Typically these repositories are used for developing software.
