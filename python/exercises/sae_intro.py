def quotient(num : float , den : float):
    if den == 0.0:
        print("Erreur : denominateur incorrect ")
        if num < 0.0:
            print("et il y a 1 nombre negatif")
        exit(1)

    if num < 0.0 or den < 0.0:
        print("Erreur : au moins 1 nombre negatif")
        exit(2)

    q = num / den  # q = quotient
    print("Quotient :", q)
    exit(0)
    
# affichage et test
print(quotient(2,1))
#print(quotient(1.5,3))
# print(quotient(5,10))
# print(quotient(-1,1))
# print(quotient(-1,0))
# print(quotient(5,0))
# print(quotient(5,-2))