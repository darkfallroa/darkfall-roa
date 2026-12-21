// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JCheckBox;

class mwr {
    public JCheckBox bnwi = null;
    public boolean bnwj = false;

    public boolean auq() {
        return this.bnwj;
    }

    public void boo(boolean bl) {
        this.bnwj = bl;
        if (this.bnwi != null) {
            this.bnwi.setSelected(!bl);
        }
    }
}

