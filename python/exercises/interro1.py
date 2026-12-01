from tkinter import*
from math import*
fen1 = Tk()
def calcul():
    R = float(entree1.get())
    Surf = pi*R**2
    result.configure(text=Surf)
    



lab1=Label(fen1,text="rayon",fg="black")
lab1.grid(row=0,columnspan = 2)
lab2=Label(fen1,text="surface",fg="black")
lab2.grid(row=0,column=2)
entree1 = Entry(fen1)
entree1.grid(row=1,columnspan=2)
but1=Button(fen1,text="Calculer",command=calcul)
but1.grid(row=2,column=2)
result = Label(fen1,text=" ",fg="black")
result.grid(row=1,column=2)
bou2 = Button(fen1,text="Quitter",command=fen1.destroy)
bou2.grid(row=3,column = 3)
fen1.mainloop()
