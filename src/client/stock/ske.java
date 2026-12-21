// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class ske
extends kay {
    private final ndk cwlf;
    private final kvo cwlg;
    private final boolean cwlh;
    private boolean aryk;
    final /* synthetic */ sjs cwli;

    ske(sjs sjs2, SFPoint sFPoint, SFSize sFSize, boolean bl, ndk ndk2) {
        this.cwli = sjs2;
        super(sjs2.cwjf, null, sFPoint, sFSize);
        this.aryk = false;
        this.cwlf = ndk2;
        this.cwlh = bl;
        this.cwlg = new kvo((kbr)sjs2.cwjf, null, SFPoint.ZERO, sFSize, sjs2.cwjq);
        this.cwlg.abi((float)sFSize.W / 32.0f, (float)sFSize.H / 32.0f);
        this.aal(this.cwlg);
        this.cah(false);
    }

    private void cah(boolean bl) {
        if (this.cwlh) {
            this.cwlg.bew(false);
            this.cwlg.abw(sjj.cwck);
        } else if (bl) {
            this.cwlg.bew(false);
            this.cwlg.abw(sjj.cwcl);
        } else {
            this.cwlg.bew(true);
        }
    }

    @Override
    public void lyq() {
        super.lyq();
        this.aryk = true;
    }

    @Override
    public void lxz() {
        super.lxz();
        if (!this.aryk) {
            return;
        }
        this.aryk = false;
        this.cwlf.observeEvent();
    }

    @Override
    public void mug() {
        super.mug();
        this.cah(true);
        this.cwli.cwjw.owt();
    }

    @Override
    public void muh() {
        super.muh();
        this.cah(false);
    }
}

