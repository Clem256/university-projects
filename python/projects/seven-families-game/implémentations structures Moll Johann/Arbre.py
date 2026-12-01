from Pile import Pile
from File import File

class Arbre:

    class Noeud:

        def __init__(self, value=0, left=None, right=None):
            self.value = value
            self.left = left
            self.right = right


    def __init__(self,valeur):
        self.racine=Arbre.Noeud(valeur,None,None)

    def est_vide(self):
        return self.racine==None

    def set_valeur(self, parent, direction, nouvelle_valeur):
        if direction == "left" and parent.left is not None:
            parent.left.value = nouvelle_valeur
            return True
        elif direction == "right" and parent.right is not None:
            parent.right.value = nouvelle_valeur
            return True
        else:
            return False

    def recherche_noeud(self, noeud:Noeud):
        p = Pile()
        p.empiler(self.racine)
        trouve=False
        while not p.est_vide() or not trouve:
            courant=p.get_sommet()
            p.depiler()
            if courant.value==noeud.value:
                trouve=True
            else:
                if courant.right != None:
                    p.empiler(courant.right)
                if courant.left != None:
                    p.empiler(courant.left)
        return trouve


    def supprimer(self:Noeud,val):
        if self.est_vide():
            return False
        if self.value==val:
            if self.left is None and self.right is None:
                self.value=None
                return True
            else:
                feuille=self.recherche_feuille()
                self.value=feuille.value
                self.supprimer(feuille, feuille.value)
                return True
        else:
            if self.left is not None:
                self.left.supprimer(val)
            if self.right is not None:
                self.right.supprimer(val)
    
    def ajouter_noeud(self, parent:Noeud, direction):
        p = Pile()
        p.empiler(self.racine)
        trouve=False
        while not p.est_vide() or not trouve:
            courant=p.get_sommet()
            p.depiler()
            if courant == parent:
                if direction=="left":
                    courant.left=Arbre.Noeud(None, None, None)
                if direction=="right":
                    courant.right=Arbre.Noeud(None, None, None)
                trouve=True
            else:
                if courant.right != None:
                    p.empiler(courant.right)
                if courant.left != None:
                    p.empiler(courant.left)

    def retirer_noeud(self, n:Noeud):
        p = Pile()
        p.empiler(self.racine)
        trouve=False
        while not p.est_vide() or not trouve:
            courant=p.get_sommet()
            p.depiler()
            if courant.left == n or courant.right==n :
                courant.left=None
                trouve=True
            else:
                if courant.right != None:
                    p.empiler(courant.right)
                if courant.left != None:
                    p.empiler(courant.left)

    def taille(self):
        taille = 0
        p = Pile()
        p.empiler(self.racine)
        while not p.est_vide():
            n=p.get_sommet()
            p.depiler()
            taille+=1
            if n.right != None:
                p.empiler(n.right)
            if n.left != None:
                p.empiler(n.left)
        return taille

    def hauteur(self):
        if self.racine is None:
            return -1  
        f = File()
        f.enfiler((self.racine, 0))
        hauteur_max = 0
        while not f.est_vide():
            courant, hauteur_actuelle = f.get_tete()
            f.defiler()
            hauteur_max = max(hauteur_max, hauteur_actuelle)
            if courant.left:
                f.enfiler((courant.left, hauteur_actuelle + 1))
            if courant.right:
                f.enfiler((courant.right, hauteur_actuelle + 1))
        return hauteur_max
    
    def parcours_prefixe(self):
        p = Pile()
        p.empiler(self.racine)
        while not p.est_vide():
            n = p.get_sommet()
            p.depiler()
            print(n.value)
            if n.right is not None:
                p.empiler(n.right)
            if n.left is not None:
                p.empiler(n.left)

    def parcours_suffixe(self):
        p = Pile()
        derniere_visite = None
        p.empiler(self.racine)
        while not p.est_vide():
            n = p.get_sommet()
            if (n.left is None and n.right is None) or (derniere_visite in [n.left, n.right]):
                print(n.value)
                derniere_visite = n
                p.depiler()
            else:
                if n.right is not None:
                    p.empiler(n.right)
                if n.left is not None:
                    p.empiler(n.left)

    def parcours_infixe(self):
        p = Pile()
        courant = self.racine
        while not p.est_vide() or courant is not None:
            if courant is not None:
                p.empiler(courant)
                courant = courant.left
            else:
                courant = p.get_sommet()
                p.depiler()
                print(courant.value)
                courant = courant.right


    def parcours_largeur(self):
        f = File()
        f.enfiler(self)
        while not f.est_vide():
            n=f.get_tete()
            f.defiler()
            print(n.val)
            if n.left != None:
                f.enfiler(n.left)
            if n.right != None:
                f.enfiler(n.right)

    def ParcoursPrefixe_recursif(self):
        if self is not None:
            print(self.value)
            if self.left:
                self.left.ParcoursPrefixe_recursif()
            if self.right:
                self.right.ParcoursPrefixe_recursif()

    def parcours_suffixe_recursif(self):
        if self is not None:
            if self.left:
                self.left.ParcoursPrefixe_recursif()
            if self.right:
                self.right.ParcoursPrefixe_recursif()
            print(self.value)

    def parcours_infixe_recursif(self, noeud=None):
        if noeud is None:
            noeud = self.racine
        if noeud is not None:
            self.parcours_infixe_recursif(noeud.left)
            print(noeud.value)
            self.parcours_infixe_recursif(noeud.right)


    def taille_recursif(self,noeud=None):
        if noeud is None:
            noeud = self.racine
        if noeud is None:
            return 0
        return 1 + self.taille_recursif(noeud.left) + self.taille_recursif(noeud.right)

    def hauteur_recursif(self,noeud=None):
        if noeud is None:
            noeud = self.racine
        if noeud is None:
            return -1
        return 1 + max(self.hauteur_recursif(noeud.left), self.hauteur_recursif(noeud.right))

    def recherche_recursif(self, val, noeud=None):
        if noeud is None:
            noeud = self.racine
        if noeud is None:
            return False
        if noeud.value == val:
            return True
        return (self.recherche_recursif(val, noeud.left) or self.recherche_recursif(val, noeud.right))


    def recherche_min_recursif(self, noeud=None):
        if noeud is None:
            noeud = self.racine
        if noeud is None:
            return float('inf')  # Retourner une grande valeur pour comparer correctement
        if noeud.left is None and noeud.right is None:
            return noeud.value
        return min(noeud.value, self.recherche_min_recursif(noeud.left), self.recherche_min_recursif(noeud.right))


    def nb_feuilles(self):
        feuilles = 0
        f = File()
        f.enfiler(self.racine)
        while not f.est_vide():
            courant = f.get_tete()
            f.defiler()
            if courant.left is None and courant.right is None:
                feuilles += 1
            if courant.left:
                f.enfiler(courant.left)
            if courant.right:
                f.enfiler(courant.right)
        return feuilles


print("--------------test Arbre binaire-----------------")
arbre = Arbre(1)
arbre.ajouter_noeud(arbre.racine, "left")
arbre.set_valeur(arbre.racine, "left", 2)
arbre.ajouter_noeud(arbre.racine, "right")
arbre.set_valeur(arbre.racine, "right", 3)
arbre.retirer_noeud(arbre.racine.left)
print("Taille de l'arbre :", arbre.taille())
print("Hauteur de l'arbre :", arbre.hauteur())
print("Nombre de feuilles :", arbre.nb_feuilles())
print("Parcours prefixe :", arbre.parcours_prefixe())
print("Parcours suffixe :", arbre.parcours_suffixe())
print("Parcours infixe :", arbre.parcours_infixe())


