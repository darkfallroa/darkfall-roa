// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JComboBox;

class iar
extends inz
implements ActionListener,
ItemListener {
    public gor cmc = null;

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)((JComboBox)actionEvent.getSource()).getSelectedItem();
        int n2 = lsq.sf(string);
        this.cmc.wR(n2);
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        this.iZU = !this.iZU;
    }
}

