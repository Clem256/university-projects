/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entre;

/**
 *
 * @author User
 */
public class staticc{
    public static int cc = 5;
    private int c;
    private int s;
    private int b;
    public staticc(int s,int b , int c){
        this.c = c;
        this.s = s;
        this.b = b;
                System.out.println("3 variable");

    }
    public staticc(int s,int b){
        this.s = s;
        this.b = b;
                System.out.println("2 variable");

    }
    public staticc(int s){
        this.s = s;
        System.out.println("Une variable");
    }
    public static int bonjour(){
        System.out.println("Test réussis");
        return 2;
    }
}
