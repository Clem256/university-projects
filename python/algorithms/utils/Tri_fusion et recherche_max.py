def fusion(l1,l2):
    liste = []
    i = 0
    j = 0
    while i<len(l1) and j<len(l2):
        if l1[i]<=l2[j]:
            liste.append(l1[i])
            i+=1
        else:
            liste.append(l2[j])
            j+=1
    while i<len(l1):
        liste.append(l1[i])
        i+=1
    while j<len(l2):
        liste.append(l2[j])
        j+=1
    return liste

def Tri_fusion(liste):
    if len(liste)<2:
        return liste
    else:
        milieu = int(len(liste)/2)
        l1 = Tri_fusion(liste[:milieu])
        l2 = Tri_fusion(liste[milieu:])
    return fusion(l1,l2)

print(Tri_fusion([23,12,54,1,7,69]))

def recherche_max(liste):
    Tri_fusion(liste)
    maxi=liste[len(liste)-1]
    return maxi
print(recherche_max([23,12,54,1,7,69]))


