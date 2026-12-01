import turtle 
import random
line = turtle.Turtle()
line.goto(0,0)
a = 0
while a < 30 :
    for i in range(3):
        turtle.colormode(255)
        turtle.color(255, 40, 5)
        r = random.randint(0,255)
        g = random.randint(0,255)
        b = random.randint(0,255)
        w = random.randint(0,30)
        f = random.randint(20,300)
    line.width(w)
    line.color(r,g,b)
    line.forward(f)
    line.left(90)
