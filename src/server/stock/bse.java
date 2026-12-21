// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.SwingUtilities;

class bse
extends ahe {
    final /* synthetic */ bwc aze;

    private bse(bwc bwc2) {
        this.aze = bwc2;
    }

    @Override
    public Object a() {
        SwingUtilities.invokeLater(new ks(this));
        return "Done";
    }

    @Override
    public void start() {
        bwc.a(this.aze, false);
        super.start();
    }

    @Override
    public void finished() {
        bwc.a(this.aze, true);
    }

    /* synthetic */ bse(bwc bwc2, kid kid2) {
        this(bwc2);
    }
}

