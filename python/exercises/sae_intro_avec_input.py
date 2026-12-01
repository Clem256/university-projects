def quotient():
    num = float(input("Numerateur:"))
    den = float(input("Denominateur :"))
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
    
quotient()