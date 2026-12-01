package packTris;

import packData.MyData;

/**
 * @author Effantin
 */



public class TriBulle extends AbstractTri {

    public TriBulle(MyData data) {
        super(data);
    }

    public void next() {
        int i;
        for (i = 0; i < data.getNbData() - 1; i++) {
            if (data.getData(i + 1).intValue() < data.getData(i).intValue()) {
                data.exchange(i + 1, i);
                return;
            }
        }
    }
}