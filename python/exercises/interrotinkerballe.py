from tkinter import *
fen1 = Tk()

def gauche():
    global x1, y1, x2, y2
    can1.coords(balle,x1-10,y1,x2-10,y2)
def droite():
    global x1, y1, x2, y2
    can1.coords(balle,x1+10,y1,x2+10,y2)
def nord():
    global x1, y1, x2, y2
    can1.coords(balle,x1,y1-10,x2,y2-10)
def sud():
    global x1, y1, x2, y2
    can1.coords(balle,x1,y1+10,x2,y2+10)
x1, y1, x2, y2 = 100,100,100,100
can1 = Canvas(fen1,bg="dark grey",height=300,width=300)
can1.grid(column=0,rowspan=6)
balle = can1.create_oval(x1,y1,x2,y2,width = 20,fill="red")
bou1 = Button(fen1,text="gauche",command=gauche)
bou1.grid(row=0,column=1)
bou2 = Button(fen1,text="Droite",command=droite)
bou2.grid(row=1,column=1)
bou3 = Button(fen1,text="Haut",command=nord)
bou3.grid(row=2,column=1)
bou4 = Button(fen1,text="Bas",command=sud)
bou4.grid(row=3,column=1)
bou5 = Button(fen1,text="Quitter",command=fen1.destroy)
bou5.grid(row=4,column=1)
fen1.mainloop()
