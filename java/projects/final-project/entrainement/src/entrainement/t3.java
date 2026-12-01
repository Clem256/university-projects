/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entrainement;

/**
 *
 * @author User
 */
public class t3 extends t2{
    private int b5;
    private String texte;
    public t3(int b5,int t1, float t2,int t3){
        super(t1,t2,t3);
        this.t3 = t3;
        this.b5 = b5;
    }

    public int getB5() {
        return b5;
    }

    public void setB5(int b5) {
        this.b5 = b5;
    }

    public String getTexte() {
        return texte;
    }

    public void setTexte(String texte) {
        this.texte = texte;
    }

    public int getT3() {
        return t3;
    }

    public void setT3(int t3) {
        this.t3 = t3;
    }

    public float getT2() {
        return t2;
    }

    public void setT2(float t2) {
        this.t2 = t2;
    }
  

    // Constructor or other methods

    @Override
    public String toString() {
        System.out.println(texte + b5 + "ijfsjifis"); 
        return texte;
    }


}
