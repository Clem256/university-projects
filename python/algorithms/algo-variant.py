from numpy import zeros
from random import*

cpt = 0
cpt2 = 0
# Vols
n = 10  # Ajout d'une valeur pour n, veuillez ajuster selon vos besoins

numv = zeros([n])
numc = zeros([n])
dest = zeros([n])
numcptr = zeros([n])
hdebenr = zeros([n])
hfinenr = zeros([n])
numsemb = zeros([n])
hdebemb = zeros([n])
hfinemb = zeros([n])
hdec = zeros([n])
retard = zeros([n])

# Passagers
p = 50  # nb passagers
numsiege = zeros([p])
prixb = zeros([p])
daten = zeros([p])
np_numsiege = zeros([p])


def gen_hdec():
    global cpt 
    cpt = cpt+4
    h = randint(6, 22)  # 2 opérations élémentaires
    m = randint(0, 59)  # 2 opérations élémentaires
    print("Fonction gen_hdec , compteur des opérations élémentaires",cpt)
    return h, m
    
#L'algorithme est composé de 4 opérations élémentaires,donc l'algo est de complexité linéaire,en O(n)

def gen_heures():
    global cpt
    h, m = gen_hdec()  # 2 opérations élémentaires
    hdec[0] = 100 * h + m  # 3 opérations élémentaires
    i = 1  # 1 opération élémentaire
    cpt = 0
    cpt = cpt+6

    while i < n - 1:  # 2 opérations élémentaires
        hdebemb[i] = h * 100 - 100 + m  # 3 opérations élémentaires
        hdebenr[i] = h * 100 - 200 + m  # 3 opérations élémentaires
        cpt = cpt+8
        if m > 49:  # 1 opération élémentaire
            m = 10 - (59 - m)  # 3 opérations élémentaires
            h = h + 1  # 2 opérations élémentaires
            cpt = cpt+6
        else:
            m = m + 10  # 2 opérations élémentaires
            cpt = cpt+2
        hfinemb[i] = h * 100 - 100 + m  # 4 opérations élémentaires
        hfinenr[i] = h * 100 - 200 + m  # 4 opérations élémentaires
        i = i + 1  # 2 opérations élémentaires
        cpt = cpt+10
        print("Fonction gen_heures,compteur des opérations élémentaires",cpt)


def gen_nums_simples():
    global cpt
    cpt = 0
    i = 0
    cpt = cpt+1 
    while i < n - 1:  # 2 opérations élémentaires
        numv[i] = i + 1  # 2 opérations élémentaires
        numc[i] = i + 1  # 2 opérations élémentaires
        dest[i] = randint(1, 60)  # 2 opérations élémentaires
        numcptr[i] = randint(1, 60)  # 2 opérations élémentaires
        numsemb[i] = randint(1, 60)  # 2 opérations élémentaires
        retard[i] = randint(-1, 60)  # 2 opérations élémentaires
        i = i + 1  # 2 opérations élémentaires
        cpt = cpt + 16
    print("Fonction gen_nums_simples,Compteur des opérations élémentaires",cpt)

gen_hdec()
gen_heures()
gen_nums_simples()


def affiche():
    global cpt
    cpt = 0
    i = 0
    cpt = 1
    while i < n - 1:
        print("N°Vol :" + "                      " + str(numv[i])) # 3 opérations élémentaires , 2 concaténation + 1 convertion de type
        print("N°compagnie :" + "                " + str(numc[i])) # 3 opérations élémentaires
        print("N°Destination :" + "              " + str(dest[i])) # 3 opérations élémentaires
        print("N°Cptr enregistrement :" + "      " + str(numcptr[i])) # 3 opérations élémentaires
        print("Heure debut enregistrement :" + " " + str(hdebenr[i])) # 3 opérations élémentaires
        print("Heure fin enregistrement :" + "   " + str(hfinenr[i])) # 3 opérations élémentaires
        print("N°Salle embarquement :" + "       " + str(numsemb[i])) # 3 opérations élémentaires
        print("Heure debut embarquement :" + "  " + str(hdebemb[i])) # 3 opérations élémentaires
        print("Heure fin embarquement :" + "    " + str(hfinemb[i])) # 3 opérations élémentaires
        print("Heure de décollage :" + "         " + str(hdec[i])) # 3 opérations élémentaires
        print("Etat du vol :" + "                " + str(retard[i]) + " minutes de retard") # 4 opérations élémentaires
        print("")
        i = i + 1 # 2 opérations élémentaires
        cpt = cpt + 36
    print("Fonction affiche,compteur des opérations élémentaires",cpt)

affiche()

# -------------------------------------------------------Algo de tri ----------------------------------------------------------------------------------------#
def echange(tab:[int], i, j):
    global cpt 
    p = tab[i] # 1 opérations élémentaires
    tab[i] = tab[j] # 1 opérations élémentaires
    tab[j] = p # 1 opérations élémentaires
    cpt = cpt+3
    print("Fonction echange,compteur des opérations élémentaires",cpt)
#L'algorithme est composé de 3 opérations élémentaires,donc l'algo est de complexité linéaire,en O(n)

def repartition(tab:[int], i_deb, i_fin):
    global cpt
    p = tab[i_deb]  # p = pivot , 1 opération élémentaire
    i = i_deb + 1 # 2 opérations élémentaires
    j = i_fin # 1 opération élémentaire
    cpt = cpt + 4
    while i < j: # 1 opérations élémentaires
        cpt = cpt+1
        if tab[i] > tab[j] and tab[j] <= p: # 3 opérations élémentaires
            echange(tab, i, j) # 3 opérations élémentaires (nombre d'opération élémentaire de la fonction échange)
            i = i + 1 # 2 opérations élémentaires
            j = j - 1 # 2 opérations élémentaires
            cpt = cpt+10
        if tab[i] <= p: #1 opérations élémentaire
            i = i + 1 # 2 opérations élémentaires
            cpt = cpt+3
            if tab[j] > p: # 1 operation élémentaire
                j = j - 1 # 2 opérations élémentaires
                cpt = cpt+3
    if tab[i] > p: # 1 operation élémentaire
        i = i - 1 # 2 opérations élémentaires
        cpt = cpt+3
    echange(tab, i, i_deb)  # 3 opérations élémentaires
    cpt = cpt+3
    return i


def tri_rapide(tab, i_deb, i_fin):
    global cpt2
    if i_fin == i_deb + 1: # 2 opérations élémentaires
        cpt2 = cpt2 +2
        if tab[i_fin] < tab[i_deb]:   # 1 opération élémentaire
            echange(tab, i_deb, i_fin) # 3 opérations élémentaires
            cpt2 = cpt2 + 3
    else:
        if i_deb < i_fin: # 1 opération élémentaire
            cpt2 =cpt2+1
            i_p = repartition(tab, i_deb, i_fin)
            tri_rapide(tab, i_deb, i_p)
            tri_rapide(tab, i_p + 1, i_fin)
    print("Fonction tri rapide,Compteur des opérations élémentaires",cpt+cpt2)



# ----------------------------------------------------------------------------Algo de recherche ------------------------------------------------------------------------------#
def recherche_lineaire(tab:[int],val):
    global cpt
    i=0
    t = len(tab)-1
    cpt = cpt+3
    while i<t:
        cpt = cpt+1
        if tab[i]==val:
            print("Valeur trouvée",val)
            cpt = cpt+1
        i=i+1
        cpt = cpt+1
    print("Fonction recherche_lineaire,compteur des opérations élémentaires",cpt)
# n correspond au nombre de tour de la boucle while
#L'algo recherche linéaire est constitué d'opération élémentaire et d'une boucle while imbriquée.Par conséquent ,la compexité correspondra au nombre de tour de la
#boucle while.La complexité sera donc linéaire vu qu'elle correspondra au nombre de tour de la boucle donc une complexité en O(n)
def recherche_dichotomie(tab:[int], val):
    global cpt
    ind = -1 # 1 opération élémentaire
    i_deb = 0 # 1 opération élémentaire
    i_fin = len(tab) - 1 # 2 opérations élémentaires
    cpt = cpt+4
    while i_deb <= i_fin and ind == -1: # 3 opérations élémentaires
        i_mill = (i_deb + i_fin) // 2 # 3 opérations élémentaires
        cpt = cpt + 6
        if tab[i_mill] == val: #1 operation élémentaire
            ind = i_mill #1 operation élémentaire
            cpt = cpt+2
        else:
            if tab[i_mill] > val: #1 operation élémentaire
                i_fin = i_mill - 1 # 2 opérations élémentaires
                cpt = cpt+3
            else:
                i_deb = i_mill + 1 # 2 opérations élémentaires
                cpt =cpt+2
    print("Fonction recherche_dichotomie,compteur des opérations élémentaires",cpt)
    return ind


# Après chaque exécution de la boucle while, l'intervalle de recherche est divisé par 2 (à un près).
# Au début du dernier tour de boucle (le k-ième),
# l'amplitude de l'intervalle initial aura donc été divisée par 2^k-1.
# Or cette amplitude est 1 donc n//2^k-1.
# Or cette amplitude est 1 donc n//2^k-1=1,
# c'est-à-dire 2>n/k-1>=1, k est le plus grand entier tel que 2^k-1<=n<2^k.
# Or ln étant une fonction croissante, on a 2^k-1 <=n <=> log(2^k-1)<=ln(n)
# <=> (k-1)ln(2)<=ln(n) <=> k-1<=ln(n)/ln(2) <=> k<=(ln(n)/ln(2))+1 <=> k=log2(n)+1.
# Dès lors la complexité de la recherche par dichotomie est logarithmique en O(log2(n)).

# -------------------------------------------------------------------- Tri croissant et décroissant -------------------------------------------------------------------------------------#
def permuter_jusqua_croissant(tab:[int], i):
    global cpt2
    j = 0
    cpt2 = cpt2 + 1
    while j < i:
        if tab[j] > tab[j + 1]:
            temp = tab[j]
            tab[j] = tab[j + 1]
            tab[j + 1] = temp
            cpt2 = cpt2 + 7
        j = j + 1
        cpt2 = cpt2 + 5
    cpt2 = cpt2 + 1
    

def tri_croissant2(tab:[int]):
    global cpt
    i = len(tab) - 1
    cpt = cpt + 3
    while i > 0:
        permuter_jusqua_croissant(tab, i)
        i = i - 1
        cpt = cpt + 3
    cpt = cpt + 1
    print("Fonction tri_croissant2,compteur des opérations élémentaires",cpt+cpt2)
    return tab


# n correspond au nombre de boucle parcouru.
# L'algo tri_croissant2 est constitué d'une boucle while parcourue n-1 fois pour chacune des valeurs de i allant de n-1 à 1 puisque la
# variable i est décrémentée de 1 à chaque tour de boucle.A chaque tour de boucle,des opérations élémentaires sont effectuées et un appel
# à la fonction permuter_jusqua_croissant.Cet algo est consté d'opérations élémentaires et d'une boucle while parcouru i fois pour chacune des valeurs de i
# allant de 0 à i-1 puisque j est incrémenté de 1 à chaque tour de boucle et j est initialisé à 0.Lors de l'éxécution du tri_croissant2 ,la boucle while
# permuter_jusqua_croissant est donc parcouru (n-1)(n-2)+...+2+1 fois
# soit (n(n-1))/2.Donc la complexité du tri_croissant2 est donc quadratique,en O(n^2)


def permuter_jusqua_decroissant(tab :[int], i):
    global cpt2
    j = 0
    cpt2 = cpt2 + 1
    while j < i:
        if tab[j] < tab[j + 1]:
            temp = tab[j]
            tab[j] = tab[j + 1]
            tab[j + 1] = temp
            cpt2 = cpt2 + 7
        j = j + 1
        cpt2 = cpt2 + 5
    cpt2 = cpt2 + 1



def tri_decroissant2(tab: [int]):
    global cpt
    i = len(tab) - 1
    cpt = cpt + 3
    while i > 0:
        permuter_jusqua_decroissant(tab, i)
        i = i - 1
        cpt = cpt + 3
    cpt = cpt + 1
    print("Fonction tri_decroissant2,compteur des opérations élémentaires",cpt+cpt2)
    return tab


# n correspond au nombre de boucle parcouru.
# L'algo tri_decroissant2 est constitué d'une boucle while parcourue n-1 fois pour chacune des valeurs de i allant de n-1 à 1 puisque la
# variable i est décrémentée de 1 à chaque tour de boucle.A chaque tour de boucle,des opérations élémentaires sont effectuées et un appel
# à la fonction permuter_jusqua_decroissant.Cet algo est consté d'opérations élémentaires et d'une boucle while parcouru i fois pour chacune des valeurs de i
# allant de 0 à i-1 puisque j est incrémenté de 1 à chaque tour de boucle et j est initialisé à 0.Lors de l'éxécution du tri_decroissant2 ,la boucle while
# permuter_jusqua_decroissant est donc parcouru (n-1)(n-2)+...+2+1 fois
# soit (n(n-1))/2.Donc la complexité du tri_decroissant2 est donc quadratique,en O(n^2)

# Les 4 algo suivant sont des versions améliorer des 4 algo précédents

def indice_mini(tab:[int], i):
    global cpt2
    i_mini = i
    cpt2 = cpt2 + 1
    while i < len(tab):
        if tab[i] < tab[i_mini]:
            i_mini = i
            cpt2 = cpt2 + 1
        i = i + 1
        cpt2 = cpt2 + 5
    cpt2 = cpt2 + 1
    return i_mini


# En notant n la taille du tableau,la boucle est parcouru n-1 fois pour aller de 1 à n-1 .Le reste de l'algo est constitué
# d'opération élémentaire ce qui implique une complexité linéaire en O(n)

def trie_croissant(tab:[int]):
    global cpt
    i = 0
    cpt = cpt + 1
    while i < len(tab) - 1:
        i_mini = indice_mini(tab, i)
        temp = tab[i]
        tab[i] = tab[i_mini]
        tab[i_mini] = temp
        i = i + 1
        cpt = cpt + 12
    print("Fonction trie_croissant,compteur des opérations élémentaires",cpt+cpt2)
    return tab


# n correspond à la taille du tableau
# L'algo trie_croissant est constitué d'une boucle while parcourue n-1 fois pour chacune des valeurs de i allant de 1 à n-1 puisque la
# variable i est incrémentée de 1 à chaque tour de boucle.A chaque tour de boucle,des opérations élémentaires sont effectuées et un appel
# à la fonction indice_mini.Cet algo est consté d'opérations élémentaires et d'une boucle while parcouru i fois pour chacune des valeurs de i
# allant de 0 à n-1 puisque i est incrémenté de 1 à chaque tour de boucle et qu'il est initialisé à 0.Lors de l'éxécution du trie_croissant ,la boucle while
# indice_mini est donc parcouru 0+1+2+....+(n-1) fois
# soit (n(n-1))/2.Donc la complexité du trie_croissant est donc quadratique,en O(n^2)

def indice_maxi(tab: [int], i: int):
    global cpt2
    i_max = i
    cpt2 = cpt2 + 1
    while i < len(tab):
        if tab[i] > tab[i_max]:
            i_max = i
            cpt2 = cpt2 + 1
        i = i + 1
        cpt2 = cpt2 + 5
    cpt2 = cpt2 + 1
    return i_max

#En notant n la taille du tableau,la boucle est parcouru n-1 fois pour aller de 1 à n-1 .Le reste de l'algo est constitué
#d'opération élémentaire ce qui implique une complexité linéaire en O(n)

def trie_decroissant(tab: [int]):
    global cpt
    i = 0
    cpt = cpt + 1
    while i < len(tab) - 1:
        i_max = indice_maxi(tab, i)
        temp = tab[i]
        tab[i] = tab[i_max]
        tab[i_max] = temp
        i = i + 1
        cpt = cpt + 12
    print("fonction trie_decroissant,compteur des opérations élémentaires",cpt+cpt2)
    return tab
# n correspond à la taille du tableau
# L'algo trie_decroissant est constitué d'une boucle while parcourue n-1 fois pour chacune des valeurs de i allant de 1 à n-1 puisque la
# variable i est incrémentée de 1 à chaque tour de boucle.A chaque tour de boucle,des opérations élémentaires sont effectuées et un appel
# à la fonction indice_maxi.Cet algo est consté d'opérations élémentaires et d'une boucle while parcouru i fois pour chacune des valeurs de i
# allant de 0 à n-1 puisque i est incrémenté de 1 à chaque tour de boucle et qu'il est initialisé à 0.Lors de l'éxécution du trie_decroissant ,la boucle while
# indice_maxi est donc parcouru 0+1+2+....+(n-1) fois
#soit (n(n-1))/2.Donc la complexité du trie_decroissant est donc quadratique,en O(n^2)
#------------------------------------------------------------Tri indirect -------------------------------------------------------------------------------------#


def indice_mini2(numsiege: [int], i: int):
    global cpt
    i_mini = i #1 opération élémentaire
    cpt = cpt+1
    while i < len(numsiege): #1 opération élémentaire
        cpt = cpt+1
        if numsiege[i] < numsiege[i_mini]: #1 opération élémentaire
            i_mini = i #1 opération élémentaire
            cpt = cpt+2
        i = i + 1
        cpt = cpt+1
    print("indice_mini2,compteur des opérations élémentaires",cpt)
    return i_mini

def trie_croissant_ind(numsiege:[int]):
    cpt2 = 0 
    i = 0
    numsiegetrie = list(range(len(numsiege))) # 4 opérations élémentaires
    cpt2 = cpt2+5
    while i < len(numsiege) - 1: # 2 opérations élémentaires
        i_mini = indice_mini2(numsiege, i)

        temp = numsiege[i] # 1 opération élémentaire
        temp2 = numsiegetrie[i] # 1 opération élémentaire

        numsiege[i] = numsiege[i_mini] # 1 opération élémentaire
        numsiegetrie[i] = numsiegetrie[i_mini] # 1 opération élémentaire

        numsiege[i_mini] = temp # 1 opération élémentaire
        numsiegetrie[i_mini] = temp2 # 1 opération élémentaire

        i = i + 1 # 1 opération élémentaire
        cpt2 = cpt2 + 9
    print("Fonction trie_croissant_ind,compteur des opérations élémentaires",cpt+cpt2)
    return numsiege, numsiegetrie

# n correspond à la taille du tableau
# L'algo trie_croissant est constitué d'une boucle while parcourue n-1 fois pour chacune des valeurs de i allant de 1 à n-1 puisque la
# variable i est incrémentée de 1 à chaque tour de boucle.A chaque tour de boucle,des opérations élémentaires sont effectuées et un appel
# à la fonction indice_mini2.Cet algo est consté d'opérations élémentaires et d'une boucle while parcouru i fois pour chacune des valeurs de i
# allant de 0 à n-1 puisque i est incrémenté de 1 à chaque tour de boucle et qu'il est initialisé à 0.Lors de l'éxécution du trie_croissant ,la boucle while
# indice_mini2 est donc parcouru 0+1+2+....+(n-1) fois
#soit (n(n-1))/2.Donc la complexité du trie_croissant est donc quadratique,en O(n^2)

def organiser(liste: [int]):
    global cpt
    i_debut = 0 #1 opération élémentaire
    i_fin = len(liste) - 1 # 2 opérations élémentaires
    cpt = cpt+3
    while i_debut < i_fin: #1 opération élémentaire
        cpt = cpt+1
        while i_debut < i_fin and liste[i_debut] <= 12: # 3 opérations élémentaires
            i_debut = i_debut + 1 # 2 opérations élémentaires
            cpt = cpt+5
        while i_debut < i_fin and liste[i_fin] > 12: # 3 opérations élémentaires
            i_fin = i_fin - 1 # 2 opérations élémentaires
            cpt = cpt+5
        if i_debut < i_fin: #1 opération élémentaire
            liste[i_debut] = liste[i_fin]  # 2 opérations élémentaires  
            liste[i_fin] = liste[i_debut] # 2 opérations élémentaires  
            i_debut = i_debut + 1  # 2 opérations élémentaires  
            i_fin = i_fin - 1  # 2 opérations élémentaires
            cpt = cpt+9

    if i_debut < len(liste) and liste[i_debut] <= 12:  # 3 opérations élémentaires  
        i_debut = i_debut + 1  # 2 opérations élémentaires
        cpt = cpt+5
    print("Fonction organiser,compteur des opérations élémentaires",cpt)

def permuter_jusqua(tab: [int]):
    global cpt
    j = 0 #1 opération élémentaire
    i = len(tab) - 1 #3 opérations élémentaires
    cpt = cpt +4
    while j < i:
        if tab[j] > tab[j + 1]: #2 opérations élémentaires
            temp = tab[j] #1 opération élémentaire
            tab[j] = tab[j + 1] #2 opérations élémentaires
            tab[j + 1] = temp #2 opérations élémentaires
        j = j + 1 #2 opérations élémentaires
   

def tri_bulle(liste: [int]):
    global cpt2
    i = len(liste) - 1 #3 opérations élémentaires
    while i > 0:  #1 opération élémentaire
        permuter_jusqua(liste)
        i = i - 1 #1 opération élémentaire
        

    print("Liste après tri à bulles :", liste)
    print("Fonction tri_bulle,compteur des opérations élémentaires",cpt+cpt2)
# L'algo tri_bulle est constitué d'une boucle while parcourue n-1 fois pour chacune des valeurs de i allant de n-1 à 1 puisque la
# variable i est décrémentée de 1 à chaque tour de boucle.A chaque tour de boucle,des opérations élémentaires sont effectuées et un appel
# à la fonction permuter_jusqua.Cet algo est consté d'opérations élémentaires et d'une boucle while parcouru i fois pour chacune des valeurs de i
# allant de 0 à i-1 puisque j est incrémenté de 1 à chaque tour de boucle.Lors de l'éxécution du tri à bulle ,la boucle while permute_jusqua est
# donc parcouru (n-1)(n-2)+...+2+1 fois
#soit (n(n-1))/2.Donc la complexité du tri à bulle est donc quadratique,en O(n^2)


##--------------Test affichage---------------------------##

cpt=0
cpt2 = 0


tab_l=[2,3,4,8,9,3]
recherche_lineaire(tab_l,3)

tab_dicho = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
val= 7
res = recherche_dichotomie(tab_dicho, val)
print("Indice de la valeur :",res)
cpt=0
cpt2 = 0
tab_croissant2 = [7, 3, 4, 9, 11]
res1 = tri_croissant2(tab_croissant2)
print("Tableau trié par ordre croissant : ",res1)
cpt=0
cpt2 = 0
tab_decroissant2 = [7, 3, 4, 9, 11]
res2 = tri_decroissant2(tab_decroissant2)
print("Tableau trié par ordre décroissant : ",res2)
cpt=0
cpt2 = 0
tab_croissant = [7, 3, 4, 9, 11]
res3 = trie_croissant(tab_croissant)
print("Tableau trié par ordre croissant (indice_mini):",res3)
cpt=0
cpt2 = 0
tab_decroissant = [7, 3, 4, 9, 11]
res4 = trie_decroissant(tab_decroissant)
print("Tableau trié par ordre décroissant (indice_maxi):",res4)
cpt=0
cpt2 = 0
tab_ind= [7, 3, 4, 9, 11]
res5=trie_croissant_ind(tab_ind)
print("Result tri indirect :",res5)
cpt=0
cpt2 = 0
liste = [8, 15, 3, 12, 20, 5, 10, 18,20,6]
organiser(liste)
tri_bulle(liste)