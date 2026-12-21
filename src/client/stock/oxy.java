// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.SwingUtilities;

class oxy
extends nvb {
    final /* synthetic */ oxh bzar;

    oxy(oxh oxh2) {
        this.bzar = oxh2;
    }

    @Override
    public Object cqc() {
        SwingUtilities.invokeLater(new oxz(this));
        return "Done";
    }

    @Override
    public void bmb() {
        this.bzar.brp(false);
        super.bmb();
    }

    @Override
    public void cqd() {
        this.bzar.brp(true);
    }
}

