// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ivg
implements ChangeListener {
    final /* synthetic */ clw cFm;

    ivg(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n2 = Integer.valueOf(clw.u(this.cFm).getValue().toString());
        int n3 = Integer.valueOf(clw.v(this.cFm).getValue().toString());
        int n4 = Integer.valueOf(clw.w(this.cFm).getValue().toString());
        if (changeEvent.getSource() == clw.u(this.cFm) && n2 < 0) {
            clw.u(this.cFm).setValue(0);
        }
        if (changeEvent.getSource() == clw.v(this.cFm) && n3 < 0) {
            clw.v(this.cFm).setValue(0);
        }
        if (changeEvent.getSource() == clw.w(this.cFm) && n4 < 0) {
            clw.w(this.cFm).setValue(0);
        }
        if (n2 > 0 || n3 > 0 || n4 > 0) {
            if (clw.t(this.cFm).isSelected()) {
                clw.t(this.cFm).setSelected(false);
            }
            if (clw.t(this.cFm).isEnabled()) {
                clw.t(this.cFm).setEnabled(false);
            }
        } else if (!clw.t(this.cFm).isEnabled()) {
            clw.t(this.cFm).setEnabled(true);
        }
    }
}

