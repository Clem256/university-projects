from tkinter import *

def cercle2():
    Can1.create_oval(120,30,220,130,width=2,outline="yellow")
def cercle3():
    Can1.create_oval(220,30,320,130,width=2,outline="blue")
def cercle4():
    Can1.create_oval(70,80,170,180,width=2,outline="green")
def cercle5():
    Can1.create_oval(170,80,270,180,width=2,outline="black")
fen1 = Tk()
balle = Canvas.create_oval(x1,y1,x2,y2,width = 2,fill="red")
Can1 = Canvas(fen1,bg="white",height=200,width=335)
Can1.grid(columnspan=6,rowspan=2)
bou1 = Button(fen1,text="Quitter",command=fen1.destroy)
bou1.grid(row=3,column= 5)
bou2 = Button(fen1,text="1",command=cercle1)
bou2.grid(row=3,column=0)
bou3 = Button(fen1,text="2",command=cercle2)
bou3.grid(row=3,column=1)
bou4 = Button(fen1,text="3",command=cercle3)
bou4.grid(row=3,column=2)
bou5 = Button(fen1,text="4",command=cercle4)
bou5.grid(row=3,column=3)
bou6 = Button(fen1,text="5",command=cercle5)
bou6.grid(row=3,column=4)
fen1.mainloop()
