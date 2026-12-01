from turtle import *
speed(0.5)
f=0
d = 600
angle = 120
up()
left(90)
forward(150)
down()
right(120)
for a in range(1,4):
    forward(d)
    right(angle)

angle=angle/2
for b in range (1,3):
    d=d/3
    for c in range(1,4):
        if f <3:
            for e in range(1,2):
                forward(d)
                left(angle)
                forward(d)
                right(angle*2)
                forward(d)
                left(angle)
                forward(d)
                right(angle*2)
                f=f+1
        elif f <5:
            forward(d)
            left(angle)
            forward(d)
            right(angle*2)
            forward(d)
            left(angle)
            forward(d)
            left(angle)
            f=f+1
        else:
            right(angle*3)
            f=f-2

for g in range(1,6):
    for h in range(1,3):
        forward(d)
        left(angle)
        forward(d)
        right(angle*2)
        forward(d)
        left(angle)
        forward(d)
        left(angle)
    right(angle*3)
d=d/3
