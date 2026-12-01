package tpthreads;

import java.util.concurrent.Semaphore;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author User
 */
public class ThreadMatch extends Thread implements Runnable {

    private String locaux;
    private String Visiteur;
    private double random_value;
    private String comment;
    private Pattern pattern;
    private Semaphore semaphore;
    public ThreadMatch(String locaux, String Visiteur , Semaphore semaphore) {
        this.semaphore = semaphore;
        this.locaux = locaux;
        this.Visiteur = Visiteur;
        pattern = Pattern.compile("But",Pattern.CASE_INSENSITIVE);
        run();
    }

    @Override
    public void run() {
        int max = 10;
        int min = 0;
        int range = max - min + 1;
        System.out.println("Debut du match entre " + locaux + " et " + Visiteur);

        for (int i = 0; i < 5; i++) {
            random_value = (Math.random() * range) + min;
//            if (semmafore == 1){
//                System.out.println("But marqué");
//            }
            try {
                Thread.sleep((long) random_value);
                comment = CommentGenerator.getRandomComment();
                Matcher matcher = pattern.matcher(comment);
                boolean match_found = matcher.find();
                if (match_found){
                    System.out.println("Release sema");
                    semaphore.release();
                    System.out.println("BUttttttttt");
                }
                else {
                    System.out.println("aquired sema" + semaphore.availablePermits());
                    semaphore.acquire();
                    System.out.println(" after aquired sema" + semaphore.availablePermits());
                    System.out.println("Problème , si after aquired sema vaut 0 , alors cela bloque au lieu de continuer");
                }

                System.out.println(locaux + "-" + Visiteur + " " + comment);
            } catch (InterruptedException e) {
                System.out.println("Erreur");
            }
            }
        System.out.println("fin de match entre " + locaux + " et " + Visiteur);

        }

    }
