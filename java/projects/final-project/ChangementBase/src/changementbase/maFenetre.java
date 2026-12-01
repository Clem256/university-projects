/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package changementbase;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;


/**
 *
 * @author User
 */
public class maFenetre extends JFrame implements ActionListener , FocusListener{
    JTextField txt;
    JButton bouton;
    JLabel label;
    JLabel label1;
    JLabel label2;
    JComboBox box;
    
    public maFenetre(){
        this.setTitle("Convertisseur base 10 vers autre base");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        init();
        bouton.addActionListener(this);
        txt.addFocusListener(this);
    }
    public void init(){
        
        label = new JLabel("Nb base 10");
        label1 = new JLabel("-> base");
        label2 = new JLabel(" ");
        txt = new JTextField("Valeur");
        bouton = new JButton("Calculer");
        String valbase[] = {"2","8","16"};
        box = new JComboBox(valbase);
        JPanel p = new JPanel();
        p.setLayout(new GridBagLayout());
        GridBagConstraints cont = new GridBagConstraints();
        cont.fill = GridBagConstraints.BOTH;
        cont.gridx = 0;
        cont.gridy = 0;
        cont.gridwidth = 2;
        p.add(label,cont);
        cont.gridx = 3;
        cont.gridy = 0;
        p.add(label1,cont);
        cont.gridx = 0;
        cont.gridy = 3;
        p.add(label2,cont);
        cont.gridx = 0;
        cont.gridy = 1;
        p.add(txt,cont);
        cont.gridx = 0;
        cont.gridy = 2;
        cont.gridwidth = 2;
        p.add(bouton,cont);
        cont.gridx = 3;
        cont.gridy = 1;
        cont.gridwidth = 2;
        p.add(box,cont);

        this.setContentPane(p);
        this.pack();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String val= box.getSelectedItem().toString();
        String res = txt.getText();
        int r = Integer.parseInt(res);
        switch(val){
             case "2":
                label2.setText(decimalToBinary(r));
                break;
            case "8":
                label2.setText(decimalToOctal(r));
                break;
            case "16":
                label2.setText(decimalToHexadecimal(r));
                break;
            default:
                System.out.println("Erreur");
        }
    }

    @Override
    public void focusGained(FocusEvent e) {
        if ( e.getSource()==txt){
            txt.setText("");
        }
    }

    @Override
    public void focusLost(FocusEvent e) {
    }

    public static String decimalToBinary(int decimal) {
        String res =  Integer.toBinaryString(decimal);
        return res;
    }
    public static String decimalToOctal(int decimal) {
        String res = Integer.toOctalString(decimal);
        return res;
    }

    public static String decimalToHexadecimal(int decimal) {
        return Integer.toHexString(decimal);
    }
}
