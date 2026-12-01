def renverser(mot):
    nouv_mot=''
    n=len(mot)
    for i in range(len(mot)):
        nouv_mot+=mot[n-1]
        n-=1
    return nouv_mot