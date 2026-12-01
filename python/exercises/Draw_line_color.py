from tkinter import *
from random import randint

def drawline():                   #Tracé d'une ligne dans le canevas can1
    global x1, y1, x2, y2, coul
    can1.create_line(x1,y1,x2,y2,width=2,fill=coul)
    # modification des coordonnées pour la ligne suivante :
    y2, y1 = y2+10, y1-10

def changecolor():            #Changement aléatoire de la couleur du tracé"
    global coul            
    pal=["purple","cyan","maroon","green","red","blue","orange","yellow"]
    c = randint(0,7)               # génère un nombre aléatoire de 0 à 7
    coul = pal[c]
    #------ Programme principal -------
# les variables suivantes seront utilisées de manière globale :
x1, y1, x2, y2 = 10, 190, 190, 10 # coordonnées de la ligne
coul = "dark green"             # couleur de la ligne
# Création du widget principal ("maître") :
fen1 = Tk()

# création des widgets "esclaves" :
can1 = Canvas(fen1,bg="dark grey",height=200,width=200)
can1.grid(row =0,column=0,rowspan=3)
bou1 = Button(fen1,text="Quitter",command=fen1.destroy)
bou1.grid(row=2,column=1)
bou2 = Button(fen1,text="Tracer une ligne",command=drawline)
bou2.grid(row=0,column=1)
bou3 = Button(fen1,text="Autre couleur",command=changecolor)
bou3.grid(row=1,column=1)
fen1.mainloop()             # démarrage du réceptionnaire d’événements
