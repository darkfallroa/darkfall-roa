// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pth
implements ActionListener {
    final /* synthetic */ psb cbmj;

    pth(psb psb2) {
        this.cbmj = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.cbmj.cbga.isSelected()) {
            this.cbmj.cbgl.setValue(0);
            this.cbmj.cbgt.setValue(0);
            this.cbmj.cbhw.setValue(0);
            this.cbmj.cbgl.setEnabled(false);
            this.cbmj.cbgt.setEnabled(false);
            this.cbmj.cbhw.setEnabled(false);
        } else {
            this.cbmj.cbgl.setEnabled(true);
            this.cbmj.cbgt.setEnabled(true);
            this.cbmj.cbhw.setEnabled(true);
        }
    }
}

