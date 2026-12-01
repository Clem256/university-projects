from binarytree import Node, tree

arbre = tree(height=3)

print("Arbre aléatoire")
print(arbre)


def taille(arbre):
    if not (arbre):
        return 0
    else:
        return 1+taille(arbre.left)+taille(arbre.right)

def hauteur(arbre):
    if not (arbre):
        return -1
    else:
        return 1+max(hauteur(arbre.left),hauteur(arbre.right))


def parcours_infixe(arbre):
    if arbre.left!=None:
        parcours_infixe(arbre.left)
    print(arbre.value)
    if arbre.right!=None:
        parcours_infixe(arbre.right)


def parcours_préfixe(arbre):
    print(arbre.value)
    if arbre.left !=None:
        parcours_préfixe(arbre.left)
    if arbre.right != None:
        parcours_préfixe(arbre.right)


def parcours_postfixe(arbre):
    if arbre.left!=None:
        parcours_postfixe(arbre.left)
    if arbre.right!=None:
        parcours_postfixe(arbre.right)
    print(arbre.value)


def parcours_largeur(arbre):
    f = []
    f.insert(0, arbre)
    while f!=[]:   #ou while f:
        noeud = f.pop()
        print(noeud.value)
        if noeud.left!=None:    # ou    if noeud.left:
            f.insert(0, noeud.left)
        if noeud.right!=None:   #ou     if noeud.right
            f.insert(0, noeud.right)

def recherche(arbre,clé=None):
    presence=False
    if arbre.value==clé:
        presence=True
    elif arbre.value>clé:
        recherche(arbre.left,clé)
    else:
        recherche(arbre.right,clé)
    return presence


print("parcours en largeur")
parcours_largeur(arbre)

print("parcours infixe")
parcours_infixe(arbre)

print("parcours préfixe")
parcours_préfixe(arbre)

print("parcours postfixe")
parcours_postfixe(arbre)

print("taille",taille(arbre))

print("hauteur",hauteur(arbre))

recherche(arbre,4)

def parcours_maladies(arb):
    if arb["sag"]!=[]:
        parcours_maladies("sag")
        return 0
    if arb["sad"]!=[]:
        parcours_maladies("sad")
        return 0
    print(arb["etiquette"])
    
    
def est_magique(self):
    if self.sag.pgde_somme()!=self.sad.pgde_somme():
        return False
    if self.sag!=None and self.sad!=None :
        return self.sag.est_magique() and self.sad.est_magique()
    return True