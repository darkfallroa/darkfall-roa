// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class shc
extends kuh
implements shn {
    private static final int cvod = 24;
    private static final int cvoe = 42;
    private static final int cvof = 128;
    private static final int cvog = 30;
    private static final int cvoh = 20;
    private static final int cvoi = 25;
    private static final double cvoj = 1.0;
    private static final int cvok = 3;
    private final ndk cvol;
    private final lfp cvom;
    private final SFComponentText cvon;
    private final let cvoo;
    private final lfp cvop;
    private final lfp cvoq;
    private final SFComponentText cvor;
    private final lez[] cvos = new lez[rle.cnqs];
    private final SFComponentText cvot;
    private final List cvou;
    private final List cvov = new ArrayList();
    boolean cvow;
    private final shl[] cvox = new shl[25];
    private final SFComponentText cvoy;
    private final kvo cvoz;
    private final SFComponentText cvpa;
    private final SFComponentText cvpb;
    private final SFComponentText cvpc;
    private final kvo cvpd;
    private final SFComponentText cvpe;
    private final SFComponentText cvpf;
    private final SFComponentText cvpg;
    private final lfp cvph;
    private final lfp cvpi;
    private final lfp ayzi;
    private final SFComponentText cvpj;
    private final nkq cvpk;
    SFGUID cvpl;
    private int cvpm = 1;
    private int cvpn;
    private boolean Initialized;
    private String bntp = "";
    private int cnra = 0;
    private int cnrb = 0;
    private int atqs = 1;
    private final ndk cvpo = new shd(this);
    private final ndk cvpp = new she(this);
    private final ndn cvpq = new shf(this);
    private final ndk cvpr = new shg(this);
    private final ndk cvps = new shh(this);
    private final ndk cvpt = new shi(this);
    private final ndk cvpu = new shj(this);
    private final ndk cvpv = new shk(this);

    public shc(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        this.cvol = ndk2;
        this.cvom = this.aab(sFGuiDarkfall, nfb.cyap.fjh(), 64);
        this.cvom.pti().aaa(true, this.cvol);
        this.cvon = sie.aaa(sFGuiDarkfall, this, sie.aax(sFGuiDarkfall), nfb.cyaq.fjh());
        this.cvoo = new let(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(100, 24), sFGuiDarkfall.axag, 40);
        this.aal(this.cvoo);
        this.cvoo.aaa(true, this.cvpq, 13, SFKeyModifier.SetOfNone);
        this.cvop = this.aab(sFGuiDarkfall, nfb.cyar.fjh(), 70);
        this.cvop.pti().aaa(true, this.cvpp);
        this.cvoq = this.aab(sFGuiDarkfall, nfb.cyas.fjh(), 70);
        this.cvoq.pti().aaa(true, this.cvpr);
        this.cvor = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), nfb.cyat.fjh());
        int n = Math.max(60, (sFSize.W - 16) / 3);
        for (int i = 0; i < this.cvos.length; ++i) {
            this.cvos[i] = sie.aaa(sFGuiDarkfall, this, sie.fqr(i), n, 20);
        }
        this.cvot = sie.aaa(sFGuiDarkfall, this, sie.abc(sFGuiDarkfall), nfb.cyau.fjh());
        this.cvou = sie.ynp();
        for (Integer n2 : this.cvou) {
            this.cvov.add(sie.aaa(sFGuiDarkfall, this, sie.fls(n2), n, 20));
        }
        for (int i = 0; i < this.cvox.length; ++i) {
            this.cvox[i] = new shl(sFGuiDarkfall, SFPoint.ZERO, new SFSize(Math.max(1, sFSize.W - 16), 40), this);
            this.aal(this.cvox[i]);
            this.cvox[i].bew(true);
        }
        this.cvoy = sie.aaa(sFGuiDarkfall, this, sie.abd(sFGuiDarkfall), nfb.cyav.fjh());
        this.cvoz = sie.aaa(sFGuiDarkfall, this, sjj.cwcw);
        this.cvpa = sie.aaa(sFGuiDarkfall, this, sie.aax(sFGuiDarkfall), "");
        this.cvpb = sie.aaa(sFGuiDarkfall, this, sie.abe(sFGuiDarkfall), "");
        this.cvpe = sie.aaa(sFGuiDarkfall, this, sie.aac(sFGuiDarkfall, sjj.cwcg), "");
        this.cvpf = sie.aaa(sFGuiDarkfall, this, sie.aac(sFGuiDarkfall, sjj.cwca), "");
        this.cvpd = sie.aaa(sFGuiDarkfall, this, sjj.cwbu);
        this.cvpc = sie.aaa(sFGuiDarkfall, this, sie.abd(sFGuiDarkfall), nfb.cybf.fjh());
        this.cvpg = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1), new kwz(sFGuiDarkfall.awtk.awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true), "");
        this.aal(this.cvpg);
        this.cvph = this.aab(sFGuiDarkfall, nfb.cyay.fjh(), 80);
        this.cvph.pti().aaa(true, this.cvpu);
        this.cvpi = this.aab(sFGuiDarkfall, "<", 30);
        this.cvpi.pti().aaa(true, this.cvps);
        this.ayzi = this.aab(sFGuiDarkfall, ">", 30);
        this.ayzi.pti().aaa(true, this.cvpt);
        this.cvpj = sie.aaa(sFGuiDarkfall, this, sie.abd(sFGuiDarkfall), "");
        this.cvpk = new nkq(sFGuiDarkfall.axkk, false);
        this.cvpk.slb().aaa(true, this.cvpv);
        this.mrg();
    }

    private lfp aab(SFGuiDarkfall sFGuiDarkfall, String string, int n) {
        lfp lfp2 = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, string);
        this.aal(lfp2);
        return lfp2;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.ymz().yls().aaa(true, this.cvpo);
        super.cnd();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.Initialized = false;
        this.ymz().yls().aaa(false, this.cvpo);
        this.cvpk.slc();
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    @Override
    public boolean cww(int n) {
        this.fnm(n > 0 ? -1 : 1);
        return true;
    }

    public void xvt() {
        this.cvpl = null;
        this.atqs = 1;
        this.cvoy.bdx(nfb.cyav.fjh());
        this.cxb();
    }

    void rxq() {
        int n;
        String string = this.cvoo.pvj().mvl();
        this.bntp = string == null ? "" : string.trim();
        this.cnra = 0;
        for (n = 0; n < this.cvos.length; ++n) {
            if (!this.cvos[n].ptk()) continue;
            this.cnra |= 1 << n;
        }
        this.cnrb = 0;
        for (n = 0; n < this.cvov.size(); ++n) {
            if (!((lez)this.cvov.get(n)).ptk()) continue;
            this.cnrb |= 1 << (Integer)this.cvou.get(n);
        }
        this.atqs = 1;
        this.cvpl = null;
        this.cxb();
    }

    void fnm(int n) {
        int n2 = Math.max(1, Math.min(this.ymz().ylx(), this.atqs + n));
        if (n2 == this.atqs) {
            return;
        }
        this.atqs = n2;
        this.cxb();
    }

    void cxb() {
        this.ymz().aac(this.bntp, this.cnra, this.cnrb, this.atqs, Math.max(1, this.cvpm));
    }

    @Override
    public void aaa(shl shl2) {
        this.cvpl = shl2.ync().cvlk;
        this.ynb();
    }

    @Override
    public void aab(shl shl2) {
        this.cvpl = shl2.ync().cvlk;
        this.byd(this.cvpl);
    }

    void byd(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        jpo jpo2 = this.ymz();
        if (sFGUID.equals(jpo2.yly())) {
            jpo2.ymd();
        } else {
            jpo2.bxz(sFGUID);
        }
        this.cvpk.slc();
        this.cvpk.aiw(1.0);
    }

    void ynb() {
        jpo jpo2 = this.ymz();
        List list = jpo2.ylt();
        this.atqs = jpo2.ylw();
        SFGUID sFGUID = jpo2.yly();
        sgl sgl2 = null;
        int n = Math.min(list.size(), Math.min(this.cvox.length, this.cvpm));
        for (int i = 0; i < this.cvox.length; ++i) {
            if (i < n) {
                sgl sgl3 = (sgl)list.get(i);
                this.cvox[i].aaa(sgl3, jpo2.ylu(), sgl3.cvlk.equals(sFGUID));
                boolean bl = sgl3.cvlk.equals(this.cvpl);
                this.cvox[i].aap(bl);
                if (bl) {
                    sgl2 = sgl3;
                }
                this.cvox[i].bew(false);
                continue;
            }
            this.cvox[i].bew(true);
        }
        this.cvoy.bdx(nfb.cyaw.fjh());
        this.cvoy.bew(n > 0);
        this.cvpj.bdx(nfb.cyax.fjh().replace("%1", String.valueOf(this.atqs)).replace("%2", String.valueOf(jpo2.ylx())).replace("%3", String.valueOf(jpo2.ylv())));
        this.cvpi.bga(this.atqs <= 1);
        this.ayzi.bga(this.atqs >= jpo2.ylx());
        this.aaa(sgl2, sFGUID, n > 0);
    }

    private void aaa(sgl sgl2, SFGUID sFGUID, boolean bl) {
        boolean bl2 = sgl2 != null;
        this.cvoz.bew(!bl2 && !bl);
        this.cvpc.bew(bl2 || !bl);
        this.cvpa.bew(!bl2);
        this.cvpb.bew(!bl2);
        this.cvpd.bew(!bl2);
        this.cvpe.bew(!bl2);
        this.cvpf.bew(!bl2);
        this.cvpg.bew(!bl2);
        this.cvph.bew(!bl2);
        if (!bl2) {
            return;
        }
        this.cvpa.bdx(nfb.cxzf.fjh().replace("%1", sgl2.cvll));
        this.cvpb.bdx(nfb.cxzd.fjh().replace("%1", String.valueOf(sgl2.cvlm)).replace("%2", String.valueOf(this.ymz().ylu())));
        String string = sie.fqs(sgl2.cvln);
        this.cvpe.bdx(string.isEmpty() ? nfb.cybb.fjh() : string);
        String string2 = sie.fqt(sgl2.cvlo);
        this.cvpf.bdx(nfb.cybc.fjh().replace("%1", string2.isEmpty() ? nfb.cybd.fjh() : string2));
        this.cvpg.bdx(sgl2.cvlp.isEmpty() ? nfb.cybe.fjh() : sgl2.cvlp);
        boolean bl3 = sgl2.cvlk.equals(sFGUID);
        this.cvph.setText((bl3 ? nfb.cyba : nfb.cyay).fjh());
    }

    void mrg() {
        int n = this.ovt();
        int n2 = this.ovu();
        int n3 = 8;
        int n4 = Math.max(1, n - 2 * n3);
        int n5 = n3;
        this.cvom.ahl(n3, n5);
        this.cvon.aaj(n3 + 64 + 10, n5, Math.max(1, n4 - 74), 24);
        int n6 = n - n3 - 70;
        int n7 = n6 - 6 - 70;
        this.cvoq.ahl(n6, n5 += 30);
        this.cvop.ahl(n7, n5);
        this.cvoo.aaj(n3, n5, Math.max(1, n7 - 6 - n3), 24);
        n5 += 30;
        int n8 = n4 / 3;
        this.cvor.bew(!this.cvow);
        this.cvot.bew(!this.cvow);
        if (this.cvow) {
            this.cvor.aaj(n3, n5, n4, 16);
            n5 += 16;
            n5 = this.aaa(this.cvos, n5, n8);
            this.cvot.aaj(n3, n5, n4, 16);
            n5 += 16;
            n5 = this.aaa(this.cvov.toArray(new lez[0]), n5, n8) + 4;
        } else {
            for (lez lez2 : this.cvos) {
                lez2.bew(true);
            }
            for (lez lez3 : this.cvov) {
                lez3.bew(true);
            }
        }
        int n9 = n2 - 30 + 3;
        this.cvpi.ahl(n3, n9);
        this.ayzi.ahl(n - n3 - 30, n9);
        this.cvpj.aaj(n3 + 36, n9, Math.max(1, n4 - 72), 24);
        int n10 = n2 - 30 - 128;
        sie.aaa(this.cvoz, n3, n10, n4, 124);
        this.cvpa.aaj(n3 + 6, n10 + 4, n4 - 12 - 90, 20);
        this.cvph.ahl(n - n3 - 6 - 80, n10 + 4);
        this.cvpe.aaj(n3 + 6, n10 + 24, n4 - 12 - 126, 16);
        this.cvpb.aaj(n - n3 - 6 - 120, n10 + 24, 120, 16);
        this.cvpf.aaj(n3 + 6, n10 + 40, n4 - 12, 16);
        sie.aaa(this.cvpd, n3 + 6, n10 + 59, n4 - 12, 1);
        this.cvpg.aaj(n3 + 6, n10 + 63, n4 - 12, 57);
        this.cvpc.aaj(n3 + 6, n10 + 62 - 9, n4 - 12, 18);
        this.cvpn = n5;
        int n11 = n10 - 4;
        this.cvpm = Math.max(1, Math.min(this.cvox.length, (n11 - this.cvpn) / 42));
        for (int i = 0; i < this.cvox.length; ++i) {
            this.cvox[i].ahm(n4, 40);
            this.cvox[i].ahl(n3, this.cvpn + i * 42);
        }
        this.cvoy.aaj(n3, this.cvpn + 20, n4, 18);
    }

    private int aaa(lez[] lezArray, int n, int n2) {
        for (int i = 0; i < lezArray.length; ++i) {
            int n3 = i % 3;
            int n4 = i / 3;
            lezArray[i].aaj(8 + n3 * n2, n + n4 * 20, n2, 20);
            lezArray[i].bew(false);
        }
        return n + (lezArray.length + 3 - 1) / 3 * 20;
    }

    private jpo ymz() {
        return ((SFGuiDarkfall)this.axfv).mfz().aogl;
    }
}

