import turtle
import colorsys
draw = turtle.Turtle()
turtle.Screen().bgcolor("black")
draw.speed(100)
n = 36
h=0
for i in range(460):
    c = colorsys.hsv_to_rgb(h,1,1)
    h+=1/n
    draw.color(c)
    draw.left(145)
    for i in range(5):
        draw.forward(300)
        draw.left(150)
turtle.down()
