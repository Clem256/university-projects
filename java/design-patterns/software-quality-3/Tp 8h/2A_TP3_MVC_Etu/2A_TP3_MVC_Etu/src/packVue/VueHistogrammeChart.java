package packVue;

import java.awt.Dimension;
import java.util.Map;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer3D;
import org.jfree.data.category.DefaultCategoryDataset;
import packModele.Observateur;
import packModele.Promotion;

public class VueHistogrammeChart extends AbstractVue implements Observateur {

    private final Histogramme histo;
    private final Promotion promotion;

    public VueHistogrammeChart(Promotion promotion) {
        this.promotion = promotion;
        histo = new Histogramme(promotion);
        this.setContentPane(histo);
        this.pack();
        promotion.addObserveur(this);
    }

    @Override
    public void update() {
        histo.updateDataset();
    }

    public class Histogramme extends ChartPanel {

        private JFreeChart chart;
        private final DefaultCategoryDataset dataset;
        private final Promotion promotion;

        public Histogramme(Promotion promotion) {
            super(null);
            this.promotion = promotion;
            this.setPreferredSize(new Dimension(285, 350));
            this.dataset = createDataset(promotion);
            this.chart = createChart(dataset);
            this.setChart(chart);
        }

        private DefaultCategoryDataset createDataset(Promotion promotion) {
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            Map<String, Integer> bacCounts = promotion.CompteBac();

            dataset.addValue(bacCounts.getOrDefault("G", 0), "Nombre", "Bac G");
            dataset.addValue(bacCounts.getOrDefault("T", 0), "Nombre", "Bac T");
            dataset.addValue(bacCounts.getOrDefault("Pro", 0), "Nombre", "Bac Pro");
            dataset.addValue(bacCounts.getOrDefault("Autres", 0), "Nombre", "Autres");

            return dataset;
        }

        private JFreeChart createChart(final DefaultCategoryDataset dataset) {
            final JFreeChart chart = ChartFactory.createBarChart3D(
                    "Série du bac", // chart title
                    "Bacs", // domain axis label
                    "Nombre", // range axis label
                    dataset, // data
                    PlotOrientation.VERTICAL, // orientation
                    true, // include legend
                    true, // tooltips
                    false // urls
            );

            final CategoryPlot plot = chart.getCategoryPlot();
            final CategoryAxis axis = plot.getDomainAxis();
            axis.setCategoryLabelPositions(
                    CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 8.0)
            );
            final BarRenderer3D renderer = (BarRenderer3D) plot.getRenderer();
            renderer.setDrawBarOutline(false);
            return chart;
        }
        public void updateDataset() {
            Map<String, Integer> bacCounts = promotion.CompteBac();
            dataset.setValue(bacCounts.getOrDefault("G", 0), "Nombre", "Bac G");
            dataset.setValue(bacCounts.getOrDefault("T", 0), "Nombre", "Bac T");
            dataset.setValue(bacCounts.getOrDefault("Pro", 0), "Nombre", "Bac Pro");
            dataset.setValue(bacCounts.getOrDefault("Autres", 0), "Nombre", "Autres");
        }
    }
}
