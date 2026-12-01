/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import ConnexionHTTP.Callback;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import javax.swing.ImageIcon;

import observateur.Observable;
import observateur.observateur;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 *
 * @author apeyt
 */
public class WeatherReport implements Callback , Observable {
    String main, description;
    double temp, temp_min, temp_max;
    double lon, lat;
    ImageIcon icon;
    ArrayList<observateur> obs = new ArrayList<>();
    public WeatherReport() {

      temp=0.0;
      temp_min=0.0;
      temp_max=0.0;
      lon=0.0;
      lat=0.0;
      main = new String();
      description = new String();
      icon = null;
    }

    @Override
    public String toString() {
        return "WeatherReport{" + "main=" + main + ", description=" + description + ", temp=" + temp + ", temp_min=" + temp_min + ", temp_max=" + temp_max + ", lon=" + lon + ", lat=" + lat + '}';
    }

    public String getMain() {
        return main;
    }
    
    public String getDescription() {
        return description;
    }

    public double getTemp() {
        return temp;
    }

    public double getTemp_min() {
        return temp_min;
    }

    public double getTemp_max() {
        return temp_max;
    }

    public double getLon() {
        return lon;
    }

    public double getLat() {
        return lat;
    }
    
    public ImageIcon getIcon() {
        return icon;
    }

    @Override
    public void onWorkDone(JSONObject jsonObj) throws JSONException {
        System.out.println("onWorkDone called");
        try {
            JSONObject mainObj = jsonObj.getJSONObject("main");
            temp = mainObj.getDouble("temp");
            temp_min = mainObj.getDouble("temp_min");
            temp_max = mainObj.getDouble("temp_max");

            JSONObject coordObj = jsonObj.getJSONObject("coord");
            lon = coordObj.getDouble("lon");
            lat = coordObj.getDouble("lat");

            JSONArray weatherArray = jsonObj.getJSONArray("weather");
            JSONObject weatherObj = weatherArray.getJSONObject(0);
            main = weatherObj.getString("main");
            description = weatherObj.getString("description");
            icon = new ImageIcon(new URL("http://openweathermap.org/img/w/" + weatherObj.getString("icon") + ".png"));

            System.out.println("Temp: " + temp);
            System.out.println("Temp Min: " + temp_min);
            System.out.println("Temp Max: " + temp_max);
            System.out.println("Lon: " + lon);
            System.out.println("Lat: " + lat);
            System.out.println("Main: " + main);
            System.out.println("Description: " + description);
            notifyObservateurs();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void addObservateur(observateur observateur) {
        obs.add(observateur);
    }

    @Override
    public void notifyObservateurs() {
        for (observateur observateur : this.obs){
            observateur.update();
        }
    }

    @Override
    public void removeObservateur(observateur observateur) {
        obs.remove(observateur);
    }
}
