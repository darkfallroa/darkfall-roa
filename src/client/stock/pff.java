// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class pff
implements ActionListener {
    final /* synthetic */ pev bzxg;

    pff(pev pev2) {
        this.bzxg = pev2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object = JOptionPane.showInternalInputDialog(this.bzxg.bzma, "New Missile Info Name");
        if (object != null && !((String)object).trim().equals("")) {
            int n = this.bzxg.txs();
            if (!((String)object).startsWith("m_")) {
                object = "m_" + (String)object;
            }
            if (!this.bzxg.bzuw.contains(object)) {
                cku cku2 = new cku();
                cku2.setName((String)object);
                cku2.setType(n);
                this.bzxg.bzws.put(object, cku2);
                this.bzxg.bzws.put(new Integer(n), cku2);
                this.bzxg.bzuw.add(object);
                this.bzxg.bzux.setListData(this.bzxg.bzuw);
                this.bzxg.bzux.revalidate();
            }
        }
    }
}

