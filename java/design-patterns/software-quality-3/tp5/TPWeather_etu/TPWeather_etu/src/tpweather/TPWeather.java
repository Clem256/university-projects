/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tpweather;

import Model.DbManager;
import View.Window;
import Model.WeatherReport;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.SQLException;
import org.json.JSONException;
import org.json.JSONObject;

/**
 *
 * @author apeyt
 */
public class TPWeather {

    /**
     * @param args the command line arguments
     * @throws java.sql.SQLException
     * @throws java.io.IOException
     * @throws java.lang.InterruptedException
     * @throws org.json.JSONException
     */
    public static void main(String[] args) throws SQLException, IOException, InterruptedException, JSONException {
        
        String url = "jdbc:sqlite:data/pollution.sqlite"; // URL of the local database
        DbManager dbm = new DbManager(url);

        /*if (dbm.isOpen())
        {
            dbm.createTable();   // Creates a table if it doesn't exist. Otherwise, it will use existing table.
            dbm.addData(1670310413,5);
            dbm.addData(1670346054,3);
            dbm.addData(1670382413,1);
            dbm.printAllData();
            dbm.removeData(1670346054);
            dbm.printAllData();
            dbm.removeAllData();
            dbm.printAllData();
            System.out.println("End");
        }
        else
        {
            System.out.println( "Database is not open!");
        }*/



        WeatherReport WR = new WeatherReport();

        /* Create and display the form */
        new Window(WR, dbm).setVisible(true);
        
    }
    
}
