from tkinter import *
def addi():
    A = float(entree1.get())
    B = float(entree2.get())
    plus = A+B
    pos.configure(text=plus)
def soust():
    A = float(entree1.get())
    B = float(entree2.get())
    moins = A-B
    pos.configure(text=moins)
def mult():
    A = float(entree1.get())
    B = float(entree2.get())
    multi = A*B
    pos.configure(text=multi)
def div():
    A = float(entree1.get())
    B = float(entree2.get())
    divi = A/B
    pos.configure(text=divi)
fen1 = Tk()
ent1=Label(fen1,text="entrer le premier nombre",fg="black")
ent1.grid(row=0,columnspan = 4)
entree1 =Entry(fen1)
entree1.grid(row=1,columnspan = 4)
ent2=Label(fen1,text="entrer le 2e nombre",fg="black")
ent2.grid(row=2,columnspan = 4)
entree2 =Entry(fen1)
entree2.grid(row=3,column=1,columnspan = 4)
bou1 = Button(fen1,text=" + ",command=addi)
bou1.grid(row=4,column=0)
bou2 = Button(fen1,text=" - ",command=soust)
bou2.grid(row=4,column=1)
bou3 = Button(fen1,text=" * ",command=mult)
bou3.grid(row=4,column=2)
bou4 = Button(fen1,text=" / ",command=div)
bou4.grid(row=4,column=3)
pos=Label(fen1,text=" ",fg="black")
pos.grid(row=5,columnspan = 4)
bou5 = Button(fen1,text="Quitter",command=fen1.destroy)
bou5.grid(row=7,columnspan = 5)
fen1.mainloop()

