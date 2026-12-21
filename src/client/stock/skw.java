// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class skw
extends kay {
    private final int cwpg;
    private final kvo cwph;
    private final kvo cwpi;
    private final SFComponentText cwpj;
    private boolean cumm;
    final /* synthetic */ skv cwpk;

    skw(skv skv2, int n, SFPoint sFPoint, SFSize sFSize) {
        this.cwpk = skv2;
        super(skv2.cwoz, null, sFPoint, sFSize);
        this.cwpg = n;
        this.cwph = new kvo(this.axfv, null, SFPoint.ZERO, sFSize, skv.cwow);
        this.cwph.abi((float)sFSize.W / 32.0f, (float)sFSize.H / 32.0f);
        this.aal(this.cwph);
        this.cwpi = new kvo(this.axfv, null, new SFPoint(0, 4), new SFSize(3, sFSize.H - 8), skv.cwow);
        this.cwpi.abi(0.09375f, (float)(sFSize.H - 8) / 32.0f);
        this.cwpi.abw(sjj.cwby);
        this.aal(this.cwpi);
        this.cwpj = new SFComponentText(this.axfv, null, new SFPoint(12, 0), new SFSize(sFSize.W - 16, sFSize.H), skv2.cwpc, ((skz)skv2.cwpa.cwpn.get((int)n)).cwpp.fjh());
        this.aal(this.cwpj);
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(0, sFSize.H - 5), new SFSize(sFSize.W, 5), skv.cwox);
        kvo2.abi((float)sFSize.W / 5.0f, 1.0f);
        this.aal(kvo2);
        this.yhx();
    }

    void yhx() {
        boolean bl = this.cwpg == this.cwpk.cijl;
        this.cwph.bew(!bl && !this.cumm);
        this.cwph.abw(bl ? sjj.cwck : sjj.cwcl);
        this.cwpi.bew(!bl);
        this.cwpj.aab(bl ? this.cwpk.cwpd : this.cwpk.cwpc);
    }

    @Override
    public void mug() {
        super.mug();
        this.cumm = true;
        this.yhx();
    }

    @Override
    public void muh() {
        super.muh();
        this.cumm = false;
        this.yhx();
    }

    @Override
    public void lxz() {
        super.lxz();
        this.cwpk.frh(this.cwpg);
    }
}

