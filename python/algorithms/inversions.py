def inversions(tableau):
    inversion=0
    ind_elem_test=0
    i=0
    while i<len(tableau):
        if tableau[i]>tableau[elem_test]:
            inversion+=1
    return inversion
print(inversions([7,5,9,6]))
