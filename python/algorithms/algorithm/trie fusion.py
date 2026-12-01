def fusionner(tab :[float],i_deb:int,i_mill:int,i_fin:int):
    temp=zeros(i_fin-i_fin+1,float) # a retrenscrire en c
    i=i_deb
    j=i_mill+1
    k=0
    while i<=i_mill and j<= i_fin:
        if tab[i]<tab[j]:
            temp[k]=tab[i]
            i=i+1
        else:
            temp[k]=tab[j]
            j=j+1
        k=k+1
    while i<= i_mill:
        temp[k]=tab[i]
        i=i+1
        k=k+1
        
    while j<= i_fin:
        temp[k]=tab[j]
        j=j+1
        k=k+1
    k=0
    while k<len(temp):
        tab[i_deb+k]=temp[k]
        k=k+1

def tri_fusion(tab:[float],i_deb,i_fin):
    i_mill=(i_deb+i_fin)//2
    if i_deb<i_fin:
        tri_fusion(tab,i_deb,i_mill)
        tri_fusion(tab,i_mill+1,i_fin)
        fusionner(tab,i_deb,i_mill,i_fin)