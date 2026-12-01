import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.OSMTileFactoryInfo;
import org.jxmapviewer.viewer.DefaultTileFactory;
import org.jxmapviewer.viewer.GeoPosition;
import org.jxmapviewer.viewer.TileFactoryInfo;
import org.jxmapviewer.painter.CompoundPainter;
import org.jxmapviewer.painter.Painter;
import org.jxmapviewer.painter.WaypointPainter;

import javax.swing.*;
import java.awt.*;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TestJx {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JXMapViewer2 Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);

            JXMapViewer mapViewer = new JXMapViewer();
            
            // Setup JXMapViewer
            TileFactoryInfo info = new OSMTileFactoryInfo();
            DefaultTileFactory tileFactory = new DefaultTileFactory(info);
            mapViewer.setTileFactory(tileFactory);

            // Set the focus
            mapViewer.setZoom(4);
            mapViewer.setAddressLocation(new GeoPosition(37.7749, -122.4194)); // San Francisco as initial location

            // Read CSV and get waypoints
            List<MyWaypoint> waypoints = readCSV("locations.csv");

            // Create a waypoint painter
            WaypointPainter<MyWaypoint> waypointPainter = new WaypointPainter<>();
            waypointPainter.setWaypoints(new HashSet<>(waypoints));

            // Create a compound painter
            List<Painter<JXMapViewer>> painters = new ArrayList<>();
            painters.add(waypointPainter);
            mapViewer.setOverlayPainter(new CompoundPainter<>(painters));

            // Add map to JFrame
            frame.add(new JScrollPane(mapViewer));
            frame.setVisible(true);
        });
    }

    public static List<MyWaypoint> readCSV(String filePath) {
        List<MyWaypoint> waypoints = new ArrayList<>();
        try (FileReader reader = new FileReader(filePath)) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);
            for (CSVRecord record : records) {
                double latitude = Double.parseDouble(record.get("latitude"));
                double longitude = Double.parseDouble(record.get("longitude"));
                String label = record.get("label");
                waypoints.add(new MyWaypoint(label, new GeoPosition(latitude, longitude)));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return waypoints;
    }
}

class MyWaypoint extends DefaultWaypoint {
    private final String label;

    public MyWaypoint(String label, GeoPosition coord) {
        super(coord);
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label + " (" + getPosition().getLatitude() + ", " + getPosition().getLongitude() + ")";
    }
}
