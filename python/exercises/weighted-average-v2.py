def moyenne(notes_ponderees):
    numerateur=0
    denominateur=0
    for couple in notes_ponderees:
        note=notes_ponderees[couple][0]
        coeff=notes_ponderees[couple][1]
        numerateur+=note*coeff
        denominateur+=coeff
    moyenne=numerateur/denominateur
    return moyenne