package td78;

import javax.swing.*;
import java.util.ArrayList;

public class VilleModel extends AbstractListModel<String> implements ComboBoxModel<String>{
   private ArrayList<String> val_f = new ArrayList<String>();
    public VilleModel(String [] val_v){
        //this.val_f.add(val_v);
    }
    @Override
    public int getSize() {
        return val_f.size();
    }

    @Override
    public String getElementAt(int index) {
        return val_f.get(index);
    }

    @Override
    public void setSelectedItem(Object anItem) {

    }

    public void addVille(String ville){
        val_f.add(ville);
        fireContentsChanged(val_f , -1, -1);
    }
    @Override
    public Object getSelectedItem() {
        return null;
    }
    public void filter(String filtre){

        for (String vi : val_f){
            if(vi.equals(filtre) ||vi.contains(filtre)){

            }
        }
    }
}
