class MaListe:
    def __init__(self):
        self.liste=[]
        
    def ajouter(self,element):
        self.liste.append(element)
        
    def supprimer(self,element):
        self;liste.remove(element)
        
    def obtenir(self, indice):
        return self.liste.index(indice)
    
    def trouver_indice(self,element):
        for i in range(self.liste):
            if element==self.liste[i]:
                return i

    def afficher(self):
        return self.liste
    
    def taille(self):
        return len(self.liste)
    
    def inverser(self):
        self.liste.reverse()
    
    def vider(self):
        self.liste.clear()
        
    def contient(self , valeur , cle=None):
        if cle != None :
            for element in self.liste :
                if cle in element :
                    return element[cle] == valeur
        else : 
            return valeur in self.liste
        return False
    
    def compter(self,element,cle=None):
        occurence=0
        for elem in self.liste:
            if elem==element:
                occurence+=1
        return occurence
    
    def trier(self,cle=None):
        if cle==None:
            self.liste.sort()
        else:
            new_liste=[]
            for element in self.liste:
                for key in self.liste[element]:
                    if key==cle:
                        new_liste.append(self.liste[element][key])
            return new_liste.sort()
        
    def trouver_doublons(self, cle=None):
        doublons=[]
        if cle is None:
            for element in self.liste:
                courant=self.supprimer(element)
                if self.contient(courant):
                    doublons.append(courant)
                    self.supprimer(courant)
        else:
                
    def filtrer_uniques(self):
        uniques=[]
        doublons=self.trouver_doublons()
        for element in self.liste:
            if element not in doublons:
                uniques.append(element)
                
    def k_plus_grand(self,indice,cle=None):
        if cle is None:
            liste_triee=self.trier()
        else:
            for element in self.liste:
                for key in self.liste[element]:
                    if key==cle:
                        liste_triee.append(self.liste[element][key])
        liste_triee.sort()
        return liste_triee[self.taille()-indice]             
    
    def fusionner(self,triee):
        nouvelle_liste=[]
        for element in self.liste:
            nouvelle_liste.append(element)
        for element in triee:
            nouvelle_liste.append(element)
        nouvelle_liste.sort()

    def rearranger_pairs_impairs(self):
        pairs=[]
        impairs=[]
        for element in self.liste:
            if element%2==0:
                pairs.append(element)
            else:
                impairs.append(element)
        self.liste=pairs+impairs

