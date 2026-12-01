def moyenne(notes_ponderees):
    numerateur = 0
    denominateur = 0
    
    for notes in notes_ponderees:
        
        note = notes[0]
        coeff = notes[1]
        numerateur += note*coeff
        denominateur += coeff
        
    moyenne=numerateur/denominateur
    
    print(moyenne)
    
moyenne([(15.0, 2), (9.0, 1), (13.0, 3)])
