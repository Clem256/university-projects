package packData;

import java.util.Random;

public class MyData {

    private int nbData;
    int t[];
    private int val;
    private int val2;
    private int temp;
    public MyData(int nbData) {
        this.nbData = nbData;
        t = new int[nbData];
        raz(nbData);
        getData(9);
        exchange(2,5);

    }

    public void raz(int nbData) {
        Random rand = new Random();
        for (int i = 0; i < nbData; i++) {
            t[i] = rand.nextInt(1000);
        }
//        for (int j = 0; j < t.length; j++) {
//            System.out.println(t[j]);
//        }
    }

    public Number getData(int index1) {
        for (int i = 0; i < t.length; i++) {
            if (i == index1) {
                val = t[i];
//                System.out.println("Valeur :" + val);
            }
        }
        return val;
    }

    public void exchange(int index1, int index2) {
       temp =  t[index1];
       t[index1] = t[index2];
       t[index2] = temp;
//        for (int j = 0; j < t.length; j++) {
//            System.out.println("Nouvelle table" + t[j]);
//        }

    }

    public int[] getT() {
        return t;
    }

    public void setT(int[] t) {
        this.t = t;
    }

    public int getNbData() {
        return nbData;
    }

    public void setNbData(int nbData) {
        this.nbData = nbData;
    }
}
