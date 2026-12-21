// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;

class ouk
implements ActionListener {
    final /* synthetic */ JComboBox bytn;
    final /* synthetic */ ouh byto;

    ouk(ouh ouh2, JComboBox jComboBox) {
        this.byto = ouh2;
        this.bytn = jComboBox;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JComboBox jComboBox = this.bytn;
        int n = jComboBox.getSelectedIndex();
        this.byto.bytc.edd(n);
        this.byto.tse();
    }
}

