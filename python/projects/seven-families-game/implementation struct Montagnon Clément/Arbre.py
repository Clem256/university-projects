class Arbre:
    def __init__(self, value=0, left=None, right=None):
        self.value = value
        self.left = left
        self.right = right

    def ParcoursPrefixe_recursif(self):
        if self.value is not None:
            print(self.value)
        if self.left:
            self.left.ParcoursPrefixe_recursif()
        if self.right:
            self.right.ParcoursPrefixe_recursif()

    def ParcoursInfixe_recursif(self):
        if self.left:
            self.left.ParcoursInfixe_recursif()
        if self.value is not None:
            print(self.value)
        if self.right:
            self.right.ParcoursInfixe_recursif()

    def ParcoursPostfixe_recursif(self):
        if self.left:
            self.left.ParcoursPostfixe_recursif()
        if self.right:
            self.right.ParcoursPostfixe_recursif()
        if self.value is not None:
            print(self.value)

    def ajouter(self, val):
        if self.value is None:
            self.value = val
        elif val < self.value:
            if self.left is None:
                self.left = Arbre(val)
            else:
                self.left.ajouter(val)
        else:
            if self.right is None:
                self.right = Arbre(val)
            else:
                self.right.ajouter(val)

    def taille_recursif(self):
        if self is None:
            return 0
        left_taille = self.left.taille_recursif() if self.left else 0
        right_taille = self.right.taille_recursif() if self.right else 0
        return 1 + left_taille + right_taille

    def hauteur_recursif(self):
        if self is None:
            return 0
        left_hauteur = self.left.hauteur_recursif() if self.left else 0
        right_hauteur = self.right.hauteur_recursif() if self.right else 0
        return 1 + max(left_hauteur, right_hauteur)

    def recherche_recursif(self, val):
        present = False
        if self is None:
            return 0
        elif val is None:
            return 0
        else:
            if self.value == val:
                present = True
            elif self.left:
                self.left.recherche_recursif(val)
            else:
                self.right.recherche_recursif(val)
        return present

    def supprimer(self, val):
        if self is None:
            return
        if self.value == val:
            self.value = None
        if self.left:
            self.left.supprimer(val)
        if self.right:
            self.right.supprimer(val)

    def parcourir_jusqua(self, val):
        if self is None:
            return False
        if self.value == val:
            return True
        if self.left and self.left.parcourir_jusqua(val):
            return True
        if self.right and self.right.parcourir_jusqua(val):
            return True
        return False

    def vider(self):
        self.value = None
        self.left = None
        self.right = None


arbre = Arbre(1)
arbre.left = Arbre(2)
arbre.right = Arbre(3)
arbre.left.left = Arbre(4)
arbre.left.right = Arbre(5)
arbre.right.left = Arbre(6)

# parcours prefix recursif
print("Parcours prefix")
arbre.ParcoursPrefixe_recursif()

# parcours infixe recursif
print("Parcours infixe")
arbre.ParcoursInfixe_recursif()

# parcours postfixe recursif
print("Parcours postfixe")
arbre.ParcoursPostfixe_recursif()

# taille arbre
print("Taille arbre")
print(arbre.taille_recursif())

# hauteur arbre
print("Hauteur arbre")
print(arbre.hauteur_recursif())

# recherche
print("Recherche arbre (si true = trouver)")
print(arbre.recherche_recursif(1))

# supprimer
print("suppression noeud / feuille")
arbre.supprimer(3)
arbre.ParcoursPrefixe_recursif()

# parcourir jusqua
print("parcourir jusqua (return true si on trouve l'élément)")
print(arbre.parcourir_jusqua(2))

# ajouter
print("Ajouter l'élement 12")
arbre.ajouter(12)
arbre.ParcoursPrefixe_recursif()

#vider
print("Afficher la partie vider")
arbre.vider()
arbre.ParcoursPrefixe_recursif()






