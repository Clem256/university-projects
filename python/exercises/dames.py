def donne_ligne(echiquier, i):
        return echiquier[i]


def donne_colonne(echiquier, j):
    colonne=[]
    for ligne in echiquier:
        colonne.append(echiquier[j])
    return colonne

def donne_diagonale_NE(echiquier, i, j):
    diagonale_NE=[]
    while i!=len(echiquier)-1 and j!=len(echiquier)-1:
        diagonale_NE.append(echiquier[i][j])
        j+=1
        i+=1
    return diagonale_NE

def donne_diagonale_NO(echiquier, i, j):
    diagonale_NO=[]
    while i!=len(echiquier)-1 and j!=0:
        diagonale_NO.append(echiquier[i][j])
        j-=1
        i+=1
    return diagonale_NO


def donne_diagonale_SE(echiquier, i, j):
    diagonale_SE=[]
    while j!=0 and i!=len(echiquier)-1:
        diagonale_SE.append(echiquier[i][j])
        j-=1
        i+=1
    return diagonale_SE

def donne_diagonale_SO(echiquier, i, j):
    diagonale_SO=[]
    while j!=0 and i!=len(echiquier)-1:
        diagonale_SO.append(echiquier[i][j])
        j-=1
        i+=1
    return diagonale_SO

def disposition_valide(echiquier):
    dispo=False
    for i in echiquier:
        for j in echiquier:
            if echiquier[i][j]==1:
                if 1 in donne_ligne(echiquier, i) and 1 in donne_colonne(echiquier, j):
                    if 1 in donne_diagonale_NO(echiquier, i, j) and 1 in donne_diagonale_NE(echiquier, i, j) and 1 in donne_diagonale_SO(echiquier, i, j) and 1 in donne_diagonale_SE(echiquier, i, j):
                        dispo = True
    return dispo
# Tests
valide = [
    [0, 0, 0, 1, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 1, 0],
    [0, 0, 1, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 1],
    [0, 1, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 1, 0, 0, 0],
    [1, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 1, 0, 0],
]

invalide = [[0, 0, 1], [1, 0, 0], [0, 1, 0]]
disposition_valide(valide)
