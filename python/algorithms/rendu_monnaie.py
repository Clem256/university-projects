def rendu_glouton(monnaie,s:int):
    piece=len(monnaie)-1
    resultat=s
    pieces_rendues=[]
    while resultat>0:
        if resultat>=monnaie[piece]:
            resultat=resultat-monnaie[piece]
            pieces_rendues.append(monnaie[piece])
        elif resultat<monnaie[piece]:
            piece-=1
    return pieces_rendues

print(rendu_glouton([1,2,5,10],14))

def rendu_dvr(monnaie,s:int):
    if s<monnaie[0]:
        return s
    if s==0:
        return 0
    else:
        for piece in monnaie:
            if piece<=s:
                minimum=1+rendu_dvr(monnaie,s-piece)
        return minimum

print(rendu_dvr([1,2,5,10],14))
print(rendu_dvr([2,5,10],1))


def ConstructListe(s:int,monnaie):
    L=[0]*(s+1)
    return rendu_TopDown(s,L,monnaie)
    
def rendu_TopDown(s:int,L,monnaie):
    if s==0:
        return 0
    elif L[s]>0:
        return L[s]
    else:
        minimum=s+1
        for piece in monnaie:
            if piece<=s:
                n=piece
                if n<minimum:
                    minimum=n
                    L[s]=rendu_TopDown(s,L,monnaie)
        return minimum
    
#print(ConstructListe(13,[1,2,5]))

def rendu_BottomUp(monnaie,s:int):
    L=[]
    valeurs=[]
    for x in range(1,s+1):
        minimum=s+1
        for i in range(len(monnaie)):
            if monnaie[i]<=x and (1+L[x-monnaie[i]]<minimum):
                minimum=1+L[s-monnaie[i]]
                v=i
            L[x].append(minimum)
            valeurs[x].append(v)
    x=s
    rendu=[]
    rendu.append(x-monnaie[valeurs[x]])
    return L[s],rendu

print(rendu_BottomUp([1,2,5,10],14))