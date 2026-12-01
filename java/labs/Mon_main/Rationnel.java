package Mon_main;
public class Rationnel {
    public int num;
    public int den;
    public void Ratio(int n,int d){
        this.num = n;
        this.den = d;
    }
    public static void affiche(int n,int d){
        System.out.println(n+"/"+d);
    }
    public static void Ratio_inv(int n,int d){
        if (d == 0 || n ==0){
            System.out.println("Erreur,result = null");
        }
        else {
            System.out.println(d+"/"+n);
        }
    }
}