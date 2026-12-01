class ListeChainee:
    class Maillon:

        def __init__(self, val):
            self._suiv = None
            self._val = val

    def __init__(self):
        self.premier = None
        self.dernier = None
        self._nbElem = 0

    def ajout(self, x):
        nouveau_maillon = ListeChainee.Maillon(x)
        if self.premier is None:
            self.premier = nouveau_maillon
            self.dernier = nouveau_maillon
        else:
            self.dernier._suiv = nouveau_maillon
            self.dernier = nouveau_maillon
        self._nbElem += 1

    def ajout_debut(self, x):
        nouveau_maillon = ListeChainee.Maillon(x)
        if self.premier is None:
            self.premier = nouveau_maillon
            self.dernier = nouveau_maillon
        else:
            nouveau_maillon._suiv = self.premier
            self.premier = nouveau_maillon
        self._nbElem += 1

    def suppr(self, p):
        prec = None
        cour = self.premier
        pos = 1
        while cour is not None and pos < p:
            prec = cour
            cour = cour._suiv
            pos += 1
        valsupp = cour._val
        if prec is None:
            self.premier = cour._suiv
        else:
            prec._suiv = cour._suiv
        if cour == self.dernier:
            self.dernier = prec
        self._nbElem -= 1
        return valsupp


    def retourner_pos(self, x):
        cour = self.premier
        i = 1
        while cour is not None:
            if cour._val == x:
                return i
            cour = cour._suiv
            i = i + 1
        return None

    def set(self, p, nouvVal):
        cour = self.premier
        pos = 1
        while cour is not None and pos < p:
            cour = cour._suiv
            pos += 1
        if cour is not None:
            cour._val = nouvVal

    def vider(self):
        self.premier = None
        self.dernier = None
        self._nbElem = 0



    def taille(self):
        return self._nbElem

    def trie(self):
        trier = False
        while trier == False:
            trier = True
            current = self.premier
            while current._suiv != None:
                suivant = current._suiv
                if current._val > suivant._val:
                    current._val, suivant._val = suivant._val, current._val
                    trier = False
                current = suivant

    def parcourir_jusqua(self, indice):
        cour = self.premier
        pos = 1
        while cour is not None and pos < indice:
            cour = cour._suiv
            pos += 1
        return cour


lc = ListeChainee()
# Test ajout et suppresion
lc.ajout(6)
lc.ajout(2)
lc.ajout(3)
print("La taille doit valoir 3 = res : " + str(lc.taille()))
lc.suppr(2)
print("La taille doit valoir 2 = res : " + str(lc.taille()))

# Test ajout au début
lc.ajout_debut(1)
print("La taille doit valoir 3 = res : " + str(lc.taille()))


# test retourner_pos
print("La valeur doit etre 1 = res : " + str(lc.retourner_pos(1)))

# test set

lc.set(2, 5)
print("Pos 5 après retourner_pos = 2 , res :", lc.retourner_pos(5))

#pacour_jusqua
val = lc.parcourir_jusqua(1)
print("Valeur à l'indice 1 :", val._val)

#trie
print("Liste avant tri:")
current = lc.premier
while current is not None:
    print(current._val)
    current = current._suiv

lc.trie()

print("\nListe après tri:")
current = lc.premier
while current is not None:
    print(current._val)
    current = current._suiv