package filtretableautest;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class Init extends JFrame {
    private JTextField filtrer = new JTextField(10);
    private JPanel p = new JPanel();
    private JTable table;
    private TableRowSorter<DefaultTableModel> sorter;

    public Init() {
        // Create the frame
        JFrame frame = new JFrame("Simple JTable Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create data for the table
        String[][] data = {
            {"1", "John", "Doe"},
            {"2", "Jane", "Smith"},
            {"3", "Kathy", "Brown"}
        };

        // Create column names
        String[] columnNames = {"ID", "First Name", "Last Name"};

        // Create the table model and JTable
        DefaultTableModel model = new DefaultTableModel(data, columnNames);
        table = new JTable(model);

        // Create the TableRowSorter and set it to the table
        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        // Add the table to a scroll pane
        JScrollPane scrollPane = new JScrollPane(table);

        // Set up the panel with GridBagLayout
        p.setLayout(new GridBagLayout());
        GridBagConstraints cont = new GridBagConstraints();
        cont.fill = GridBagConstraints.BOTH;

        // Add the filter text field
        cont.gridx = 0;
        cont.gridy = 0;
        p.add(filtrer, cont);

        // Add the scroll pane containing the table
        cont.gridx = 0;
        cont.gridy = 1;
        p.add(scrollPane, cont);

        // Add key listener to the filter text field
        filtrer.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String text = filtrer.getText();
                if (text.trim().length() == 0) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, 1));
                }
            }
        });

        // Set frame size and make it visible
        frame.add(p);
        frame.setSize(400, 200);
        frame.setVisible(true);
    }


    }

