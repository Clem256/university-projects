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
for l in range(1,7):
    for k in range(1,3):
        for i in range(1,3):
            for j in range(1,3):
                forward(d)
                left(angle)
                forward(d)
                right(angle*2)
                forward(d)
                left(angle)
                forward(d)
                left(angle)
            right(angle*3)
        left(angle*3)
    right(angle*3)
d=d/3
for r in range(1,7):
    for q in range(1,3):
        for p in range(1,3):
            for o in range(1,3):
                for n in range(1,3):
                    for m in range(1,3):
                        forward(d)
                        left(angle)
                        forward(d)
                        right(angle*2)
                        forward(d)
                        left(angle)
                        forward(d)
                        left(angle)
                    right(angle*3)
                left(angle*3)
            right(angle*3)
        left(angle*3)
    right(angle*3)
d=d/3
for z in range(1,7):
    for y in range(1,3):
        for x in range(1,3):
            for w in range(1,3):
                for v in range(1,3):
                    for u in range(1,3):
                        for t in range(1,3):
                            for s in range(1,3):
                                forward(d)
                                left(angle)
                                forward(d)
                                right(angle*2)
                                forward(d)
                                left(angle)
                                forward(d)
                                left(angle)
                            right(angle*3)
                        left(angle*3)
                    right(angle*3)
                left(angle*3)
            right(angle*3)
        left(angle*3)
    right(angle*3)
