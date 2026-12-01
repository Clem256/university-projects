import turtle as t
import colorsys
t.bgcolor("black")
t.speed("fastest")
d = 2
def draw():
    global d
    for j in range(10):
        color = colorsys.hsv_to_rgb(d, 1, 1)
        d+=0.2
        t.fillcolor(color)
        t.begin_fill()
        t.fd(20)
        t.right(30)
        t.fd(20)
        t.lt(20)
        t.end_fill()
for j in range(18):
    t.goto(0,0)
    draw()

 
    
  

    
t.exitonclick()
