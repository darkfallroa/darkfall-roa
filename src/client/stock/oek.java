// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oek
implements ActionListener {
    final /* synthetic */ oec bwxj;

    oek(oec oec2) {
        this.bwxj = oec2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        nhv.aav(0, this.getClass().getName(), "actionPerformed() : jaja");
        if (this.bwxj.bwwl != null && this.bwxj.bwwp.getSelectedItem() != null) {
            this.bwxj.bwwl.bqi((String)this.bwxj.bwwp.getSelectedItem());
        }
    }
}

