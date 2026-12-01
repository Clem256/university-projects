import turtle 
import random
draw = turtle.Turtle()
c = 150
draw.goto(0,0)
while True :
    for i in range(3):
        turtle.colormode(255)
        turtle.color(255, 40, 5)
        r = random.randint(0,255)
        g = random.randint(0,255)
        b = random.randint(0,255)
    draw.color(r,g,b)
    draw.width(5)
    for a in range(0,5) :
        draw.forward(c)
        draw.left(120)
        draw.forward(c)
        draw.right(48)
    c = c -20
    draw.penup()
    draw.right(45)
    draw.forward(20)
    draw.left(45)
    draw.pendown()
    






    