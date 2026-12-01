/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entrainement.ds;

/**
 *
 * @author User
 */
public abstract class objet implements Changement{
    private couleur blanc;
    public objet(){
       blanc =  couleur.blanc;
       calculCoo();
    }

    @Override
    public void calculCoo() {
        System.out.println("test");
        forme f = new forme("carree",blanc);
    }
    public abstract void t();

}
