// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class shl
extends kuh {
    static final int cvqf = 40;
    private static final int cvqg = 16;
    private static final int cvqh = 74;
    private static final int cvqi = 46;
    private static final int cvqj = 6;
    final shn cvqk;
    private final kvo cvql;
    private final SFComponentText cvqm;
    private final SFComponentText cvqn;
    private final SFComponentText cvqo;
    private final kvo[] cvqp = new kvo[7];
    private final lfp cvqq;
    sgl cvqr;
    private boolean ass;
    private final ndk cvqs = new shm(this);

    public shl(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, shn shn2) {
        super(sFGuiDarkfall, null, sFPoint, sFSize, sFGuiDarkfall.axar);
        this.cvqk = shn2;
        this.cvql = sie.aaa(sFGuiDarkfall, this, sjj.cwcw);
        this.cvqm = sie.aaa(sFGuiDarkfall, this, sie.aaz(sFGuiDarkfall), "");
        this.cvqn = sie.aaa(sFGuiDarkfall, this, sie.aac(sFGuiDarkfall, sjj.cwcg), "");
        this.cvqo = sie.aaa(sFGuiDarkfall, this, sie.abe(sFGuiDarkfall), "");
        for (int i = 0; i < this.cvqp.length; ++i) {
            this.cvqp[i] = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(16, 16), nkh.btxu);
            this.aal(this.cvqp[i]);
            this.cvqp[i].bew(true);
        }
        this.cvqq = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(74, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cyay.fjh());
        this.aal(this.cvqq);
        this.cvqq.pti().aaa(true, this.cvqs);
        this.mrg();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    @Override
    public void lyq() {
        super.lyq();
        if (this.cvqr != null) {
            this.cvqk.aaa(this);
        }
    }

    private void mrg() {
        int n;
        int n2 = this.ovt();
        int n3 = this.ovu();
        sie.aaa(this.cvql, 0, 0, n2, n3 - 2);
        int n4 = n2 - 8 - 74;
        this.cvqq.ahl(n4, (n3 - 2 - 20) / 2);
        int n5 = n4 - 6 - 46;
        this.cvqo.aaj(n5, 2, 46, 18);
        int n6 = n4 - 6;
        for (n = this.cvqp.length - 1; n >= 0; --n) {
            if (this.cvqp[n].ovr()) continue;
            this.cvqp[n].ahl(n6 -= 18, 20);
        }
        n = Math.max(1, n5 - 6 - 8);
        this.cvqm.aaj(8, 2, n, 18);
        this.cvqn.aaj(8, 20, Math.max(1, n6 - 6 - 8), 16);
    }

    public void aaa(sgl sgl2, int n, boolean bl) {
        this.cvqr = sgl2;
        this.cvqm.bdx(sgl2.cvll);
        String string = sie.fqs(sgl2.cvln);
        this.cvqn.bdx(string.isEmpty() ? nfb.cybb.fjh() : string);
        this.cvqo.bdx(sgl2.cvlm + " / " + n);
        for (int i = 0; i < this.cvqp.length; ++i) {
            nkh nkh2;
            int n2 = i + 1;
            nkh nkh3 = nkh2 = (sgl2.cvlo & 1 << n2) != 0 ? sie.fqq(n2) : null;
            if (nkh2 == null) {
                this.cvqp[i].bew(true);
                continue;
            }
            this.cvqp[i].aag(nkh2);
            this.cvqp[i].abi(16.0f / (float)nkh2.btxx.W, 16.0f / (float)nkh2.btxx.H);
            this.cvqp[i].bew(false);
        }
        this.cvqq.setText((bl ? nfb.cyaz : nfb.cyay).fjh());
        this.cvqq.bga(bl);
        this.mrg();
    }

    public void aap(boolean bl) {
        this.ass = bl;
        this.cvql.abw(bl ? sjj.cwck : sjj.cwcw);
    }

    public sgl ync() {
        return this.cvqr;
    }

    public boolean ahe() {
        return this.ass;
    }
}

