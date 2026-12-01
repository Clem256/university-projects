def calcul_egyptien(a,b):
    if a==1:
        return b
    if a%2==0:
        return calcul_egyptien(a/2,b*2)
    else:
        return calcul_egyptien(a-1,b)
calcul_egyptien(4,5)
