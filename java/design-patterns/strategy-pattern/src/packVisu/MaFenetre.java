package packVisu;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import packData.MyData;
import packTris.*;

/**
 * @author brice.effantin
 */
public class MaFenetre extends JFrame {


        private MyData data;
        private JButton btNext = new JButton("Next");
        private JComboBox combo = new JComboBox();
        private BarGraph barGraph;
        private JButton start = new JButton("Start");
        private JButton stop = new JButton("Stop");
        private JButton raz = new JButton("RAZ");

        public MaFenetre(MyData data) {
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.data = data;
            barGraph = new BarGraph(data);

            combo.addItem("Tri Bulle 1");
            combo.addItem("Tri Bulle 2");
            combo.addItem("Tri Selection");

            this.getContentPane().setLayout(new GridBagLayout());
            GridBagConstraints gc = new GridBagConstraints();
            gc.fill = GridBagConstraints.HORIZONTAL;
            gc.gridx = 0;
            gc.gridy = 0;
            this.getContentPane().add(btNext, gc);
            gc.gridy++;
            this.getContentPane().add(barGraph, gc);
            gc.gridy++;
            this.getContentPane().add(combo, gc);
            gc.gridy++;
            this.getContentPane().add(start, gc);
            gc.gridy++;
            this.getContentPane().add(stop, gc);
            gc.gridy++;
            this.getContentPane().add(raz, gc);

            this.pack();

            btNext.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    TriBulle tb = new TriBulle(data);
                    System.out.println("testnext");
                    revalidate();
                    repaint();
                }
            });
        }
}
