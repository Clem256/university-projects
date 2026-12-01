from collections import deque
G={'A': ['B','D','E'], 
 'B': ['B','C'], 
 'C': ['B','D'], 
 'D': ['A','C','E'], 
 'E': ['A','D','G','F'], 
 'F': ['E','G'], 
 'G': ['E','F','H'], 
 'H': ['G'] }

def parcours_largeur_graphe(g,u):
    file=deque()
    F=deque(g)
    file.enfiler(u)
    while F != ():
        
    

