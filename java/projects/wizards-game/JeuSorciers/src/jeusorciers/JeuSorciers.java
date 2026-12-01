package jeusorciers;
import java.util.Scanner ;
import java.util.ArrayList ;
import java.util.HashMap ;

public class JeuSorciers {
    private static Scanner saisie = new Scanner(System.in) ;
    private static ArrayList<Joueur> joueurs = new ArrayList<>() ;
    private static HashMap<String, Integer> association = new HashMap<>() ;
    
    public static void initialiserJoueur(int i) {
        System.out.print("Entrez le nom du joueur " + i + " : ") ;
        String nom = saisie.nextLine() ;
        joueurs.add(new Joueur(nom)) ;
    }
    
    public static int initialiserSorciers() {
        System.out.print("Entrez le nombre de sorciers de chaque joueur : ") ;
        int nbSorciers = saisie.nextInt() ;
        return nbSorciers ;
    }
    
    public static void initialiserPartie() {
        System.out.print("Entrez le nombre de joueurs : ") ;
        int nbJoueurs = saisie.nextInt() ;
        saisie.nextLine() ;  // Pour vider le tampon
        System.out.println("Attention, chaque nom de joueur doit etre different des precedents.") ;
        for (int i=1 ; i <= nbJoueurs ; i++)
            initialiserJoueur(i) ;
        int nbSorciers = initialiserSorciers() ;
        saisie.nextLine() ;  // Pour vider le tampon
        for (int i=0 ; i < joueurs.size() ; i++) {
            joueurs.get(i).genereSorciers(nbSorciers) ;
            association.put(joueurs.get(i).getNom(), i) ;
        }
    }
    
    public static void echange(int i, int j) {
        Joueur temp = joueurs.get(i) ;
        joueurs.set(i, joueurs.get(j)) ;
        joueurs.set(j, temp) ;
    }
    
    public static void afficheClassement() {
        int i_mini ;
        for (int i=0 ; i < joueurs.size()-1 ; i++) {
            i_mini = i ;
            for (int j=i+1 ; j < joueurs.size() ; j++) {
                if (joueurs.get(j).getNbPoints() < joueurs.get(i_mini).getNbPoints() )
                    i_mini = j ;
            }
            echange(i, i_mini) ;
        }
        for (int i=0 ; i < joueurs.size() ; i++)
            System.out.println(joueurs.get(i)) ;
    }
    
    public static void main(String[] args) {
        initialiserPartie() ;
        int nbJoueurs = joueurs.size() ;
        int nbSorciers = 2*Sorcier.getNbSorciers() ;
        Joueur attaquant ;
        Joueur adversaire ;
        int sorcierAttaque ;
        int sorcierDefend ;
        for (int num_tour=0 ; num_tour < nbSorciers ; num_tour++) {
            System.out.println("\n---------- Tour numero "+(num_tour+1) + " ----------") ;
            for (int i=0 ; i < nbJoueurs ; i++)
                joueurs.get(i).afficheSorciers() ;
        
            attaquant = joueurs.get(num_tour%nbJoueurs) ;
            System.out.print(attaquant.getNom() + " doit choisir un adversaire : " ) ;
            adversaire = joueurs.get(association.get(saisie.nextLine())) ;
            System.out.print(attaquant.getNom() + " doit choisir un numero de sorcier attaquant : " ) ;
            sorcierAttaque = saisie.nextInt() ;
            saisie.nextLine() ;  // Pour vider le tampon
            System.out.print(attaquant.getNom() + " doit choisir un numero de sorcier defenseur : " ) ;
            sorcierDefend = saisie.nextInt() ;
            saisie.nextLine() ;  // Pour vider le tampon
            attaquant.attaque(adversaire, sorcierAttaque, sorcierDefend);
            
        }
        
        afficheClassement() ;
        /*
        Sorcier s1 = new SorcierBois() ;
        System.out.println(s1);
        Sorcier s2 = new SorcierFeu() ;
        System.out.println(s2);
        Sorcier s3 = new SorcierEau() ;
        System.out.println(s3);
        System.out.println("nbSorciers : " + Sorcier.getNbSorciers());
        System.out.println(s1.bonus(s2));
        System.out.println(s2.bonus(s1));
        int resultat = s1.combat(s2) ;
        System.out.println(resultat);
        System.out.println(s1);
        System.out.println(s2);
        resultat = s2.combat(s1) ;
        System.out.println(resultat);
        System.out.println(s1);
        System.out.println(s2);
        */
        /*
        Joueur j1 = new Joueur("J1") ;
        Joueur j2 = new Joueur("J2") ;
        System.out.println(j1);
        j1.afficheSorciers();
        System.out.println(j2);
        j2.genereSorciers(3);
        j2.afficheSorciers();
        
        j1.genereSorciers(3);
        j1.afficheSorciers();
        j1.attaque(j2, 3, 1);
        System.out.println(j1);
        j1.afficheSorcier(3);
        j2.afficheSorcier(1);
        */
        
        
        
    }
    
}
