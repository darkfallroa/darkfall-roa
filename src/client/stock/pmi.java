// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultListModel;

class pmi
implements ActionListener {
    final /* synthetic */ pmh caqb;

    pmi(pmh pmh2) {
        this.caqb = pmh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.caqb.bojd.getText();
        if (string != null && string.trim() == "") {
            string = null;
        }
        int n = -1;
        String string2 = this.caqb.bzsv.getText();
        if (string2 != null && string2.trim() != "") {
            try {
                n = Integer.parseInt(string2);
            }
            catch (NumberFormatException numberFormatException) {
                n = -1;
            }
        }
        this.caqb.boji = this.caqb.caqa.abs(string, n);
        DefaultListModel defaultListModel = new DefaultListModel();
        for (int i = 0; i < this.caqb.boji.size(); ++i) {
            defaultListModel.addElement(this.caqb.boji.get(i));
        }
        this.caqb.bojh.setModel(defaultListModel);
        if (this.caqb.boji.size() <= 10) {
            this.caqb.bojh.setVisibleRowCount(this.caqb.boji.size());
        } else {
            this.caqb.bojh.setVisibleRowCount(10);
        }
    }
}

