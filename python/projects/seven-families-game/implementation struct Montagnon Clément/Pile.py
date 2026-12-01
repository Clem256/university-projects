class Pile:
    class Maillon:
        def __init__(self, val):
            self.suiv = None
            self.val = val

    def __init__(self):
        self.sommet = None

    def empiler(self, e):
        nouv_maillon = Pile.Maillon(e)
        nouv_maillon.suiv = self.sommet
        self.sommet = nouv_maillon

    def depiler(self):
        if self.est_vide():
            return None
        carteasuppr = self.sommet
        self.sommet = self.sommet.suiv
        return carteasuppr.val

    def get_sommet(self):
        if self.est_vide():
            return None
        return self.sommet.val

    def est_vide(self):
        return self.sommet is None

    def vider(self):
        self.sommet = None

    def taille(self):
        taille = 0
        cour = self.sommet
        while cour is not None:
            cour = cour.suiv
            taille += 1
        return taille

    def parcourir_jusqua(self, valeur):
        cour = pile.sommet
        while cour is not None:
            if cour.val == valeur:
                return True
            cour = cour.suiv
        return False


# vérification du fonctionnement

pile = Pile()

pile.empiler(12)
pile.empiler(144)
pile.empiler(1024)

print(pile)

print("Depilage 1 : " + str(pile.depiler()))
print("Depilage 2 : " + str(pile.depiler()))
print("Depilage 3 : " + str(pile.depiler()))
print("Depilage 4 : " + str(pile.depiler()))

# sommet

pile.empiler(100)
pile.empiler(150)
pile.empiler(200)
print("Doit afficher 200 : " + str(pile.get_sommet())) # doit afficher 200
pile.depiler()
print("Doit afficher 150 : " + str(pile.get_sommet())) # doit afficher 150
pile.depiler()
pile.depiler()

# fonction est vide

pile.empiler(40000)
print("Doit afficher false : " + str(pile.est_vide())) # doit retourner False
pile.depiler()
print("Doit afficher true : " + str(pile.est_vide())) # doit retourner True, vu que la pile est vide

# taille de la pile

pile.empiler(128)
print("Taille de la pile vaut 1 : " + str(pile.taille()))
pile.empiler(400)
print("Taille de la pile vaut 2 : " + str(pile.taille()))

pile.empiler(12)
pile.empiler(144)
pile.empiler(1024)
print("Element 144 présent ? :", pile.parcourir_jusqua(144))
print("Element 1000 présent ? : ", pile.parcourir_jusqua(1000))

print("Cela doit valoir None : " + str(pile.vider()))
