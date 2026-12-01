class Pile:
    class Maillon: 
        def __init__(self, val):
            self.suiv=None
            self.val=val

    def __init__(self):
        self.sommet=None
        
    def empiler(self, e):
        nouv_maillon=Pile.Maillon(e)
        nouv_maillon.suiv=self.sommet
        self.sommet=nouv_maillon

    def depiler(self):
        if self.est_vide():
            return None  # Rien à dépiler
        carteasuppr=self.sommet
        self.sommet=self.sommet.suiv
        return carteasuppr.val
        
    def get_sommet(self):
        if self.est_vide():
            return None  #si pile vide
        return self.sommet.val

    def est_vide(self):
        return self.sommet==None

    def taille(self):
        taille=0
        cour=self.sommet
        while cour!=None:
            cour=cour.suiv
            taille+=1
        return taille
print("-------------test pile----------------")
p = Pile()
p.empiler(3)
print(p.get_sommet())
print(p.taille())
p.depiler()
print(p.get_sommet())
print(p.taille())