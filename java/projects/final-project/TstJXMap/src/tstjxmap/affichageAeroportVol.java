/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tstjxmap;

/**
 *
 * @author User
 */
import org.jxmapviewer.viewer.GeoPosition;
import org.jxmapviewer.viewer.Waypoint;
import org.jxmapviewer.viewer.WaypointPainter;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import org.jxmapviewer.JXMapViewer;

public class affichageAeroportVol extends JFrame {
    private JXMapViewer map = new JXMapViewer();
    private Set<Waypoint> waypoints = new HashSet<>();
    private JButton loadCsvButton = new JButton("Load CSV");

    public affichageAeroportVol() {
        init();
    }

    public void init() {
        this.setTitle("Affichage Aeroport Vol");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 600);
        this.setLayout(new BorderLayout());

        JPanel controlPanel = new JPanel();
        controlPanel.add(loadCsvButton);
        this.add(controlPanel, BorderLayout.NORTH);
        this.add(map, BorderLayout.CENTER);

        loadCsvButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Aeroport> aeroports = LectureCsvAeroport.lireTXT("chemin/vers/votre/fichier.csv");
                for (Aeroport aeroport : aeroports) {
                    double latRad = calculx(aeroport.latDeg, aeroport.latMin, aeroport.latSec, aeroport.latOrient);
                    double lonRad = calculy(aeroport.lonDeg, aeroport.lonMin, aeroport.lonSec, aeroport.lonOrient);
                    double latitude = Math.toDegrees(latRad);
                    double longitude = Math.toDegrees(lonRad);
                    waypoints.add((Waypoint) new GeoPosition(latitude, longitude));
                }
                updateWaypoints();
            }
        });

        this.setVisible(true);
    }

    public void updateWaypoints() {
        WaypointPainter<Waypoint> waypointPainter = new WaypointPainter<>();
        waypointPainter.setWaypoints(waypoints);
        map.setOverlayPainter(waypointPainter);
    }

    public double calculx(int latDeg, int latMin, int latSec, String orientation) {
        int sign = orientation.equals("N") ? 1 : -1;
        return sign * Math.toRadians(latDeg + latMin / 60.0 + latSec / 3600.0);
    }

    public double calculy(int lonDeg, int lonMin, int lonSec, String orientation) {
        int sign = orientation.equals("E") ? 1 : -1;
        return sign * Math.toRadians(lonDeg + lonMin / 60.0 + lonSec / 3600.0);
    }


    }

