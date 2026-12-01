package vue;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot3D;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer3D;
import org.jfree.chart.renderer.category.StackedBarRenderer;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.general.DatasetUtilities;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.general.PieDataset;
import org.jfree.util.Rotation;
import tp1qualitedev.Data;

public class Fenetre extends JFrame {

    private Data d;
    private JMenuBar menuBar = new JMenuBar();
    private JMenu menu = new JMenu("Diagramme");
    private JMenuItem ratio = new JMenuItem("Ration H/F");
    private JMenuItem categorie = new JMenuItem("Categorie");
    private JMenuItem ageCate = new JMenuItem("Age Categorie");

    public Fenetre() throws FileNotFoundException {
        setTitle("Titanic");
        d = new Data();
        initComponents();
        setSize(700, 500);
    }

    public void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menu.add(ratio);
        menu.add(categorie);
        menu.add(ageCate);
        menuBar.add(menu);
        this.setJMenuBar(menuBar);

        this.pack();

        ratio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                pie();
            }
        });
        categorie.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                barre();
            }
        });
        ageCate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                DiagMulti();
            }
        });
    }

    public void pie() {
        DefaultPieDataset dataPie = new DefaultPieDataset();
        dataPie.setValue("Homme", d.getNbH());
        dataPie.setValue("Femme", d.getNbF());
        JFreeChart chart = createPie(dataPie);
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(500, 270));
        setContentPane(chartPanel);
        revalidate();
        repaint();
    }

    private JFreeChart createPie(final PieDataset dataset) {
        final JFreeChart chart = ChartFactory.createPieChart3D(
                "Répartition Hommes/Femmes",
                dataset,
                true,
                true,
                false
        );

        final PiePlot3D plot = (PiePlot3D) chart.getPlot();
        plot.setStartAngle(290);
        plot.setDirection(Rotation.CLOCKWISE);
        plot.setForegroundAlpha(0.5f);
        plot.setNoDataMessage("No data to display");
        return chart;
    }

    private void barre() {
        double[][] data = {
            {d.getCrewMort(), d.getPremierMort(), d.getSecondMort(), d.getTroisiemeMort()},
            {d.getCrewVivant(), d.getPremierVivant(), d.getSecondVivant(), d.getTroisiemeVivant()}
        };

        String[] ligne = {"Morts", "Vivants"};
        String[] colonne = {"Crew", "Premier", "Second", "Troisieme"};

        CategoryDataset dataset = DatasetUtilities.createCategoryDataset(ligne, colonne, data);
        JFreeChart chart = createChart(dataset);

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(500, 270));
        setContentPane(chartPanel);
        revalidate();
        repaint();
    }

    private JFreeChart createChart(final CategoryDataset dataset) {
        final JFreeChart chart = ChartFactory.createBarChart3D(
                "Catégories de survivants et défunts",
                "Catégorie",
                "Nombre",
                dataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        final CategoryPlot plot = chart.getCategoryPlot();
        final CategoryAxis axis = plot.getDomainAxis();
        axis.setCategoryLabelPositions(CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 8.0));

        final BarRenderer3D renderer = (BarRenderer3D) plot.getRenderer();
        renderer.setDrawBarOutline(false);

        return chart;
    }

    private void DiagMulti() {
        double[][] dataNb = {{d.getPopCrew(),d.getPopPremier(),d.getPopSecond(),d.getPopTroisieme()},
            
    };
    String[] ligne = {"Crews", "Premier", "Second", "Troisieme"};
    String[] colonne = {"Composante"};
    final CategoryDataset dataset = DatasetUtilities.createCategoryDataset(colonne, ligne, dataNb);
    final JFreeChart chart = createChartMulti1(dataset);
    final ChartPanel chartPanel = new ChartPanel(chart);

    chartPanel.setPreferredSize (

    new java.awt.Dimension(500, 270));
    setContentPane(chartPanel);

    revalidate();

    repaint();
}
private JFreeChart createChartMulti1(final CategoryDataset dataset) {
        
        final JFreeChart chart = ChartFactory.createStackedBarChart(
            "Stacked Bar Chart Demo 2",
            "Category",                  // domain axis label
            "Value",                     // range axis label
            dataset,                     // data
            PlotOrientation.HORIZONTAL,  // the plot orientation
            true,                        // include legend
            true,                        // tooltips
            false                        // urls
        );

        final CategoryPlot plot = (CategoryPlot) chart.getPlot();
        final StackedBarRenderer renderer = (StackedBarRenderer) plot.getRenderer();
        renderer.setItemLabelsVisible(true);
        
        return chart;
        
    }
}
