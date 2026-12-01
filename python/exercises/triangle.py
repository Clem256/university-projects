from turtle import *
color(0,0,0)
width(1)
speed(0)
cote=400
r=1
etage=1

begin_fill()
for i in range (0,3):
    forward(cote)
    left(120)
end_fill()
color("white")
for t in range (0,6):
    for e in range (0,etage): #nombre etage
        up()
        setheading(0)
        goto(0,0)
        down()
        left(60)
        fd((cote/r)*(e+1))
        setheading(180)
        
        for i in range (0,etage-e): #triangle par etage
            left(180)
            fd(cote/r)
            left(180)
            begin_fill()
            for i in range (0,3): #triangle
                fd(cote/r)
                left(120)
            end_fill()
    etage=etage*2
    r=r*2
