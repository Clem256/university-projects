package packVue;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.general.PieDataset;
import packModele.Observateur;
import packModele.Promotion;

import java.awt.*;
import java.util.Map;

public class VueCamembertChart extends AbstractVue implements Observateur {

    private final Camembert camembert;

    public VueCamembertChart(Promotion promotion) {
        camembert = new Camembert(promotion);
        this.setContentPane(camembert);
        this.pack();
        promotion.addObserveur(this);
    }
    @Override
    public void update() {
        camembert.updateDataset();
    }

    public class Camembert extends ChartPanel {

        private JFreeChart chart;
        private DefaultPieDataset dataset;
        private final Promotion promotion;

        public Camembert(Promotion promotion) {
            super(null);
            this.promotion = promotion;
            this.dataset = createDataset();
            this.setPreferredSize(new Dimension(450, 350));
            chart = createChart(dataset);
            this.setChart(chart);
        }

        private DefaultPieDataset createDataset() {
            DefaultPieDataset dataset = new DefaultPieDataset();
            Map<String, Integer> cptDep = promotion.CompteDepartement();
            for (Map.Entry<String, Integer> entry : cptDep.entrySet()) {
                dataset.setValue(entry.getKey(), entry.getValue());
            }
            return dataset;
        }

        public void updateDataset() {
            dataset.clear();
            Map<String, Integer> cptDep = promotion.CompteDepartement();
            for (Map.Entry<String, Integer> entry : cptDep.entrySet()) {
                dataset.setValue(entry.getKey(), entry.getValue());
            }
        }
        private JFreeChart createChart(PieDataset dataset) {
            JFreeChart chart = ChartFactory.createPieChart3D(
                    "Départements",  // Titre
                    dataset,        // Données
                    true,           // Inclure une légende
                    true,
                    false
            );
            return chart;
        }
    }
}
