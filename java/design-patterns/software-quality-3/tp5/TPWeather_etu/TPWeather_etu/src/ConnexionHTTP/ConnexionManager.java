/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ConnexionHTTP;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
/**
 *
 * @author apeyt
 */
public class ConnexionManager {

    public static final String URL_Weather = "https://api.openweathermap.org/data/2.5/weather?q=lyon,fr&units=metric&lang=fr&appid=12d280e46e338336b3b077bc8ea73326";
    private static ConnexionManager manager = null;
    private final Callback callWeather;

    private ConnexionManager(Callback callWeather){
        this.callWeather = callWeather;
    }

    public static ConnexionManager getConnexionManager(Callback callW){  // Point d'entrée du singleton : une seule instance possible
        if (manager==null){
            manager = new ConnexionManager(callW); // Appel du contructeur privé
            manager.loadWeather();
        }
        return manager;
    }

    public void loadWeather() {
        System.out.println("avant mle ther");
        ConnexionThread connexionThread = new ConnexionThread(callWeather, URL_Weather);

        connexionThread.start();
        System.out.println("apres le tth");
    }
}
