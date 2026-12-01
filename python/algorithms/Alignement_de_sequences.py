def souschaineBinaire(str1:str,binaire:str):
    souschaineBin=[]
    e=0
    for i in range(len(str1)):
        if str1[i]==binaire[e] and str1[i+1]==binaire[e+1]:
            souschaineBin.append(1)
            e+=1
        else:
            souschaineBin.append(0)

    return souschaineBin
print(souschaineBinaire("CATGGACTA","CAGAT"))

