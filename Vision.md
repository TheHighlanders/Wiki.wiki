Computer Vision 
	Open CV: A big library with a lot of algorithms that helps with visions 
	
	Run vision code on RoboRio, on a Drive station laptop, on a co-processer. 
		RP was mentioned. It was also mentioned that it was used to use Vision. 
GRIP 
Computer vision engine
Is now an  open source project on Github
	It has:  Image Sources, Operations palettes, pipeline and image preview 
	It is also click and Drag 
	You can remove noise

	You adjust sliders instead of writing code. 
		You can write code but it takes longer
	You can get the images after kick off
	Java based??

1. Add a camera
2. add the URL
3. add a threshold 
	rgb 
4. Use sliders to identify object (Which is most likely a fancy light tape)  
5. erdoe gets rid of noise	
	Dilate is like the opposite of erdoe. Increases the size of the object after the erode shrinks it
6. Find contours 
	Finds outline of the object
7. filter contoures 
	use width and height
	min ratio seems to help get rid of other contours that you don't want 
8. After finding contures, ntpiblish contrours 
9. look at outline viewer???? 
10. Publish Video 
	Smart dash board has a pull in that 
	Saves videos 
	You can send this info to other team member 

On smart dashboard, it can track the object

*It seems like you need to add code in order to run GRIP. *// This info is probably online	