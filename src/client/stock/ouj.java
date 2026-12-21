// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class ouj
implements ActionListener {
    final /* synthetic */ ouh bytm;

    ouj(ouh ouh2) {
        this.bytm = ouh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (JOptionPane.showConfirmDialog(this.bytm.bwdk, "Are you sure you want to save the terrain mesh? Original file can only be recovered from network.") == 0) {
            moo moo2 = (moo)this.bytm.bwdk.atj(4101);
            this.bytm.bwdk.aaa(moo2, null, null);
        }
    }
}

