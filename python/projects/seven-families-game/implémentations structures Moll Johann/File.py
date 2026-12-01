class File:

    class MaillonDouble: 

        def __init__(self, val):
            self.suiv=None
            self.prec=None
            self.val=val


    def __init__(self):
        self.tete=None
        self.queue=None

    def enfiler(self, e):
        nouv_maillon=File.MaillonDouble(e)
        if self.est_vide():
            self.tete=nouv_maillon
            self.queue=nouv_maillon
        else:
            self.queue.suiv=nouv_maillon
            nouv_maillon.prec=self.queue
            self.queue=nouv_maillon

    def defiler(self):
        if self.est_vide():
            return None
        ancienne_tete=self.tete
        self.tete=self.tete.suiv
        if self.tete!=None:
            self.tete.prec=None#si tete non null alors pas de precedent car c la tete
        else:
            self.queue=None #si la tete est vide alors la queue aussi et donc la file aussi
        return ancienne_tete

    def est_vide(self):
        return self.tete==None or self.tete.val==None
        
    def get_tete(self):
        if self.est_vide():
            return None
        return self.tete.val

    def taille(self):
        cour=self.tete
        taille=0
        while cour!=None:
            cour=cour.suiv
            taille+=1
        return taille
    
    def __contains__(self,val):
        cour=self.tete
        trouve=False
        while cour!=None and not trouve:
            if cour.val==val:
                trouve=True
            cour=cour.suiv
        return trouve
print("-------------test file----------------")   
f = File()
f.enfiler(1)
print(f.taille())
print(f.get_tete())
f.defiler()
print(f.taille())
print(f.get_tete())