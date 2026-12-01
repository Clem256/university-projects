class Pile:

    def __init__(self):

        self.elements = []

    def empiler(self, valeur):

        self.elements.append(valeur)

    def depiler(self):

        assert self.elements != [], 'La pile n'est pas vide'
        return self.elements.pop()

    def tete(self):

        assert self.elements != [], 'La pile n'est pas vide'
        return self.elements[-1]

    def est_vide(self):

        return self.elements == []

    def taille(self):

        return len(self.elements)
