// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

class ous
implements ActionListener {
    final /* synthetic */ ouh bytv;

    ous(ouh ouh2) {
        this.bytv = ouh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        boolean bl = true;
        if (this.bytv.bytj.isSelected()) {
            bl = false;
            this.bytv.bysz = 4;
        } else {
            this.bytv.bysz = 0;
        }
        ((JButton)this.bytv.bysy.get(1)).setEnabled(bl);
        ((JButton)this.bytv.bysy.get(3)).setEnabled(bl);
        ((JButton)this.bytv.bysy.get(5)).setEnabled(bl);
        this.bytv.tse();
    }
}

