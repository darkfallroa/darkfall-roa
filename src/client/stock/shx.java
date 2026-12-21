// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class shx
extends kuh {
    private static final int cvum = 20;
    private static final int cvun = 16;
    private static final int cvuo = 20;
    private static final int cvup = 16;
    private static final int cvuq = 26;
    private static final int cvur = 20;
    private static final int cvus = 64;
    private static final int cvut = 74;
    private static final int cvuu = 110;
    private static final int cvuv = 3;
    private final SFComponentText cvuw;
    private final SFComponentText cvux;
    private final lez cvuy;
    private final SFComponentText cvuz;
    private final lez[] cvva = new lez[rle.cnqs];
    private final SFComponentText cvvb;
    private final List cvvc;
    private final List cvvd = new ArrayList();
    private final SFComponentText cvve;
    private final let cvvf;
    private final lfp cvvg;
    private final kvo cvvh;
    private String cvvi = null;
    private final SFComponentText cvvj;
    private final SFComponentText cvvk;
    private final kvo cvvl;
    private final sgz[] cvvm = new sgz[20];
    private final kvo cvvn;
    private final SFComponentText cvvo;
    private final SFComponentText cvvp;
    private int cvvq;
    private int kym;
    private int cvvr;
    private boolean Initialized;
    private final ndk cvvs = new shy(this);
    private final ndk cvvt = new shz(this);

    public shx(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        int n = Math.max(1, sFSize.W - 16);
        int n2 = Math.max(60, n / 3);
        this.cvuw = sie.aaa(sFGuiDarkfall, this, sie.aax(sFGuiDarkfall), nfb.cycu.fjh());
        this.cvux = sie.aaa(sFGuiDarkfall, this, sie.abe(sFGuiDarkfall), "");
        this.cvuy = sie.aaa(sFGuiDarkfall, this, nfb.cycv.fjh(), n, 20);
        this.cvuz = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), nfb.cyat.fjh());
        for (int i = 0; i < this.cvva.length; ++i) {
            this.cvva[i] = sie.aaa(sFGuiDarkfall, this, sie.fqr(i), n2, 20);
        }
        this.cvvb = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), nfb.cycw.fjh());
        this.cvvc = sie.ynp();
        for (Integer n3 : this.cvvc) {
            this.cvvd.add(sie.aaa(sFGuiDarkfall, this, sie.fls(n3), n2, 20));
        }
        this.cvve = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), nfb.cycy.fjh());
        this.cvvf = new let(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(Math.max(1, n - 74 - 6), 24), sFGuiDarkfall.axag, 200);
        this.aal(this.cvvf);
        this.cvvg = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(74, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cycx.fjh());
        this.aal(this.cvvg);
        this.cvvg.pti().aaa(true, this.cvvt);
        this.cvvh = sie.aaa(sFGuiDarkfall, this, sjj.cwbu);
        this.cvvj = sie.aaa(sFGuiDarkfall, this, sie.aax(sFGuiDarkfall), "");
        this.cvvk = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), nfb.cyak.fjh());
        this.cvvl = sie.aaa(sFGuiDarkfall, this, sjj.cwbu);
        for (int i = 0; i < this.cvvm.length; ++i) {
            this.cvvm[i] = new sgz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n, 24));
            this.aal(this.cvvm[i]);
            this.cvvm[i].bew(true);
        }
        this.cvvn = sie.aaa(sFGuiDarkfall, this, sjj.cwcw);
        this.cvvo = sie.aaa(sFGuiDarkfall, this, sie.aay(sFGuiDarkfall), nfb.cyal.fjh());
        this.cvvp = sie.aaa(sFGuiDarkfall, this, sie.abd(sFGuiDarkfall), nfb.cyam.fjh());
        this.mrg();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.ymz().omt().aaa(true, this.cvvs);
        this.nmv();
        this.ynm();
        super.cnd();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.Initialized = false;
        this.ymz().omt().aaa(false, this.cvvs);
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    @Override
    public boolean cww(int n) {
        this.fqp(this.cvvr - n);
        return true;
    }

    void nmv() {
        int n;
        jpo jpo2 = this.ymz();
        String string = jpo2.ylz() + "|" + jpo2.yma() + "|" + jpo2.ymb() + "|" + jpo2.ymc();
        this.cvux.bdx((jpo2.ylz() ? nfb.cycz : nfb.cyda).fjh());
        if (string.equals(this.cvvi)) {
            return;
        }
        this.cvvi = string;
        this.cvuy.bgn(jpo2.ylz());
        for (n = 0; n < this.cvva.length; ++n) {
            this.cvva[n].bgn((jpo2.yma() & 1 << n) != 0);
        }
        for (n = 0; n < this.cvvd.size(); ++n) {
            ((lez)this.cvvd.get(n)).bgn((jpo2.ymb() & 1 << (Integer)this.cvvc.get(n)) != 0);
        }
        this.cvvf.pvj().bao(jpo2.ymc());
    }

    void ynl() {
        int n;
        int n2 = 0;
        for (n = 0; n < this.cvva.length; ++n) {
            if (!this.cvva[n].ptk()) continue;
            n2 |= 1 << n;
        }
        n = 0;
        for (int i = 0; i < this.cvvd.size(); ++i) {
            if (!((lez)this.cvvd.get(i)).ptk()) continue;
            n |= 1 << (Integer)this.cvvc.get(i);
        }
        String string = rle.cku(this.cvvf.pvj().mvl());
        this.ymz().aaa(this.cvuy.ptk(), n2, n, string);
    }

    void ynm() {
        int n;
        List list = this.ymz().ylr();
        this.kym = Math.min(list.size(), this.cvvm.length);
        for (n = 0; n < this.cvvm.length; ++n) {
            if (n < this.kym) {
                this.cvvm[n].aaa((sgk)list.get(n));
                continue;
            }
            this.cvvm[n].clear();
        }
        this.cvvj.bdx(nfb.cyaj.fjh().replace("%1", String.valueOf(list.size())));
        n = this.kym == 0 ? 1 : 0;
        this.cvvn.bew(n == 0);
        this.cvvo.bew(n == 0);
        this.cvvp.bew(n == 0);
        this.fqp(this.cvvr);
    }

    private void mrg() {
        int n = this.ovt();
        int n2 = 8;
        int n3 = Math.max(1, n - 2 * n2);
        int n4 = n3 / 3;
        int n5 = n2;
        this.cvuw.aaj(n2, n5, 110, 20);
        this.cvux.aaj(n2 + 110, n5, Math.max(1, n3 - 110), 20);
        this.cvuy.aaj(n2, n5 += 22, n3, 20);
        this.cvuz.aaj(n2, n5 += 24, n3, 16);
        n5 += 16;
        n5 = this.aaa(this.cvva, n5, n4);
        this.cvvb.aaj(n2, n5, n3, 16);
        n5 += 16;
        n5 = this.aaa(this.cvvd.toArray(new lez[0]), n5, n4) + 4;
        this.cvve.aaj(n2, n5, n3, 16);
        this.cvvg.ahl(n - n2 - 74, n5 += 16);
        this.cvvf.aaj(n2, n5, Math.max(1, n3 - 74 - 6), 24);
        sie.aaa(this.cvvh, n2, n5 += 24 + n2, n3, 1);
        this.cvvj.aaj(n2, n5 += 1 + n2, n3, 20);
        this.cvvk.aaj(n2, n5 + 20, n3, 16);
        this.cvvq = n5 + 20 + 16 + 4;
        sie.aaa(this.cvvl, n2, this.cvvq - 1, n3, 1);
        for (sgz sgz2 : this.cvvm) {
            sgz2.ahm(n3, 24);
        }
        sie.aaa(this.cvvn, n2, this.cvvq + n2, n3, 64);
        this.cvvo.aaj(n2, this.cvvq + n2 + 10, n3, 18);
        this.cvvp.aaj(n2, this.cvvq + n2 + 32, n3, 18);
        this.fqp(this.cvvr);
    }

    private int aaa(lez[] lezArray, int n, int n2) {
        for (int i = 0; i < lezArray.length; ++i) {
            lezArray[i].aaj(8 + i % 3 * n2, n + i / 3 * 20, n2, 20);
        }
        return n + (lezArray.length + 3 - 1) / 3 * 20;
    }

    private int ynn() {
        int n = this.cvvq + 8;
        return Math.max(1, (this.ovu() - n - 8) / 26);
    }

    private void fqp(int n) {
        int n2 = this.ynn();
        this.cvvr = Math.max(0, Math.min(n, this.kym - n2));
        int n3 = this.cvvq + 8;
        for (int i = 0; i < this.cvvm.length; ++i) {
            int n4 = i - this.cvvr;
            boolean bl = i < this.kym && n4 >= 0 && n4 < n2;
            this.cvvm[i].bew(!bl);
            if (!bl) continue;
            this.cvvm[i].ahl(8, n3 + n4 * 26);
        }
    }

    private jpo ymz() {
        return ((SFGuiDarkfall)this.axfv).mfz().aogl;
    }
}

