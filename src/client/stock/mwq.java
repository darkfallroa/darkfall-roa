// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JComboBox;

class mwq
extends mwr
implements ActionListener,
ItemListener {
    public dyp bnwh = null;

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)((JComboBox)actionEvent.getSource()).getSelectedItem();
        int n = dyq.asz(string);
        this.bnwh.cgl(n);
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        this.bnwj = !this.bnwj;
    }
}

