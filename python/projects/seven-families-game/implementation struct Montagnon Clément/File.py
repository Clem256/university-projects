class File:
    class MaillonDouble:

        def __init__(self, val):
            self.suiv = None
            self.prec = None
            self.val = val

    def __init__(self):
        self.tete = None
        self.queue = None

    def enfiler(self, e):
        nouv_maillon = File.MaillonDouble(e)
        if self.est_vide():
            self.tete = nouv_maillon
            self.queue = nouv_maillon
        else:
            self.queue.suiv = nouv_maillon
            nouv_maillon.prec = self.queue
            self.queue = nouv_maillon

    def defiler(self):
        if self.est_vide():
            return None
        ancienne_tete = self.tete
        self.tete = self.tete.suiv
        if self.tete is not None:
            self.tete.prec = None
        else:
            self.queue = None
        return ancienne_tete

    def est_vide(self):
        return self.tete is None or self.tete.val is None

    def vider(self):
        self.tete = None
        self.queue = None

    def get_tete(self):
        if self.est_vide():
            return None
        return self.tete

    def taille(self):
        cour = self.tete
        taille = 0
        while cour is not None:
            cour = cour.suiv
            taille += 1
        return taille

    def parcour_jusqua(self, valeur):
        cour = self.tete
        while cour is not None:
            if cour.val == valeur:
                return True
            cour = cour.suiv
        return False


# Création d'une file
f = File()

# Enfiler des éléments
f.enfiler(10)
f.enfiler(20)
f.enfiler(30)
print("Taille après enfiler (doit être 3):", f.taille())

# Défilage d'éléments
print("Défilage (doit être 10):", f.defiler().val)
print("Taille après défilage (doit être 2):", f.taille())

# Vérifier si la file est vide
print("La file est vide (doit être False):", f.est_vide())

# Obtenir la tête de la file
print("Tête de la file (doit être 20):", f.get_tete().val)

# Défilage jusqu'à ce que la file soit vide
print("Défilage (doit être 20):", f.defiler().val)
print("Défilage (doit être 30):", f.defiler().val)
print("La file est vide ?:", f.est_vide())

# parcourir jusqua

f.enfiler(10)
f.enfiler(20)
f.enfiler(30)
print("Element 20 présent ?:", f.parcour_jusqua(10))
print("Element 9 présent ? :", f.parcour_jusqua(9))

print("Doit afficher None :" + str(f.vider()))
