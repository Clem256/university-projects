import turtle 
import random
line = turtle.Turtle()
line.color("green")
line.goto(0,0)
line.width(1)
a = 0
l = 20
while a < 10 :
    line.forward(l)
    line.left(90)
    l = l+20
    a=a+1
