// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pud
implements ChangeListener {
    final /* synthetic */ psb cbnm;

    pud(psb psb2) {
        this.cbnm = psb2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n = Integer.valueOf(this.cbnm.cbgl.getValue().toString());
        int n2 = Integer.valueOf(this.cbnm.cbgt.getValue().toString());
        int n3 = Integer.valueOf(this.cbnm.cbhw.getValue().toString());
        if (changeEvent.getSource() == this.cbnm.cbgl && n < 0) {
            this.cbnm.cbgl.setValue(0);
        }
        if (changeEvent.getSource() == this.cbnm.cbgt && n2 < 0) {
            this.cbnm.cbgt.setValue(0);
        }
        if (changeEvent.getSource() == this.cbnm.cbhw && n3 < 0) {
            this.cbnm.cbhw.setValue(0);
        }
        if (n > 0 || n2 > 0 || n3 > 0) {
            if (this.cbnm.cbga.isSelected()) {
                this.cbnm.cbga.setSelected(false);
            }
            if (this.cbnm.cbga.isEnabled()) {
                this.cbnm.cbga.setEnabled(false);
            }
        } else if (!this.cbnm.cbga.isEnabled()) {
            this.cbnm.cbga.setEnabled(true);
        }
    }
}

