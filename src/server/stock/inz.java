// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JCheckBox;

class inz {
    public JCheckBox iZT = null;
    public boolean iZU = false;

    public boolean isIgnore() {
        return this.iZU;
    }

    public void mm(boolean bl2) {
        this.iZU = bl2;
        if (this.iZT != null) {
            this.iZT.setSelected(!bl2);
        }
    }
}

