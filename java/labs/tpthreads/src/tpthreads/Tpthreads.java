/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tpthreads;

import java.util.concurrent.Semaphore;

/**
 *
 * @author User
 */
public class Tpthreads {
    private static String locaux1 = "Paris";
    private static String visiteur1 = "Marseille";
    private static String locaux2 = "Lyon";
    private static String visiteur2 = "Monaco";
    private static String locaux3 = "Paris";
    private static String visiteur3 = "Marseille";

    public static void main(String[] args) {
        Semaphore semaphore = new Semaphore(0);
        CommentGenerator cg = new CommentGenerator();
        ThreadMatch th1 = new ThreadMatch(locaux1, visiteur1 , semaphore);
        ThreadMatch th2 = new ThreadMatch(locaux2, visiteur2 , semaphore);
        ThreadMatch th3 = new ThreadMatch(locaux3, visiteur3 , semaphore);
        //runnable
        Thread t1 = new Thread(th1);
        Thread t2 = new Thread(th2);
        Thread t3 = new Thread(th3);

        t1.start();
        try {
            th1.join();
        } catch (Exception ex) {
        }
        t2.start();

        try {
            th2.join();
        } catch (Exception e) {
        }
        t3.start();

        try {
            th3.join();
        } catch (Exception e) {
        }
    }

}
