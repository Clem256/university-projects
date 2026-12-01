package packVisu;

import javax.swing.JPanel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DatasetUtilities;
import packData.MyData;


/**
 * @author Eric
 */
public class BarGraph extends JPanel {
   
    private MyData data;
    public BarGraph(MyData data){
        this.data = data;
        CategoryDataset dataset = barre(data);
        JFreeChart chart = createChart(dataset);
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new java.awt.Dimension(800, 600));
        this.add(chartPanel);
    }
     private CategoryDataset barre(MyData data) {
         DefaultCategoryDataset dataset = new DefaultCategoryDataset();
         for (int i = 0 ; i < data.getNbData() ; i++){
            dataset.addValue(data.getData(i),"note"+i , "");
         }
        return dataset;
    }
    private JFreeChart createChart(CategoryDataset dataset){
        final JFreeChart chart = ChartFactory.createBarChart3D(
                "Algo de trie",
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

        return chart;
    }
}
