// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;

class sbm
extends iqg {
    final /* synthetic */ boolean ctzx;
    final /* synthetic */ qtn ctzy;

    sbm(qtn qtn2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, hsa hsa2, hsf hsf2, boolean bl, boolean bl2, boolean bl3) {
        this.ctzy = qtn2;
        this.ctzx = bl3;
        super(sFGuiDarkfall, string, sFPoint, hsa2, hsf2, bl, bl2);
    }

    @Override
    protected boolean nfo() {
        if (this.ctzx) {
            return false;
        }
        return this.aric != null;
    }

    @Override
    public void lyq() {
        if ((this.aric == null || this.ctzx) && !this.axfv.paf()) {
            this.ovx();
            this.nfs().anuw.aaa(this, this.axfv.ozi());
            return;
        }
        super.lyq();
    }

    @Override
    public void mug() {
        super.mug();
        this.ctzy.mug();
    }

    @Override
    public void muh() {
        super.muh();
        this.ctzy.muh();
    }
}

