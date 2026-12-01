class File:

    def __init__(self):

        self.elements = []

    def enfiler(self, valeur):

        self.elements.append(valeur)

    def defiler(self):

        assert self.elements != [], 'La file n'est pas vide'
        return self.elements.pop(0)

    def tete(self):

        assert self.elements != [], 'La file n'est pas vide'
        return self.elements[0]

    def est_vide(self):

        return self.elements == []

    def taille(self):

        return len(self.elements)
