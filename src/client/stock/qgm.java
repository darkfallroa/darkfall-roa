// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qgm
extends kgd
implements qgd {
    final SFGuiDarkfall cepg;
    final qgt ceph;
    private final int[] cepi;
    private final lfp[] cepj;
    private final List cepk = new ArrayList();
    private final SFComponentText cepl;
    private final lfp cepm;
    private final lfp cepn;
    private final SFComponentText cepo;
    private final SFComponentText cepp;
    private final qgs cepq;
    private qge cepr;
    private kgb cena;
    nkj ceps;
    int cept;
    int assh = 0;
    int cenu = 1;
    private static final int cepu = 16;
    private static final int cepv = 30;
    private static final int cepw = 8;
    private static final int cepx = 4;
    private static final int cepy = 22;
    private static final int cepz = 6;
    private static final int ceqa = 90;
    private static final int ceqb = 140;
    private final kwy ceqc = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ceqd = new kwz(new kbp("Arial", 11, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final ndk ceqe = new qgo(this);
    private final ndk ceqf = new qgp(this);
    private final ndk ceqg = new qgq(this);
    private final ndk ceqh = new qgr(this);

    public qgm(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, int[] nArray) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        Object object;
        int n;
        int n2;
        int n3;
        this.cepg = sFGuiDarkfall;
        this.cepi = nArray;
        this.cept = nArray.length > 0 ? nArray[0] : 0;
        this.ceph = new qgt();
        this.cepj = new lfp[nArray.length];
        int n4 = Math.max(0, this.ovt() - 32);
        int n5 = 8;
        int n6 = nArray.length;
        int n7 = n6 > 0 ? Math.max(60, (n4 - (n6 - 1) * 4) / n6) : n4;
        for (n3 = 0; n3 < n6; ++n3) {
            n2 = nArray[n3];
            n = 16 + n3 * (n7 + 4);
            object = new lfp((kbr)sFGuiDarkfall, "Grid section " + n2, new SFPoint(n, n5), new SFSize(n7, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, this.ein(n2).fjh());
            this.aal((SFComponent)object);
            this.cepj[n3] = object;
            qgn qgn2 = new qgn(this, n2);
            ((SFControlButton)object).pti().aaa(true, qgn2);
            this.cepk.add(qgn2);
        }
        n3 = n5 += 28;
        this.cepl = new SFComponentText(sFGuiDarkfall, "Grid header", new SFPoint(16, n5), new SFSize(n4, 30), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), this.ein(this.cept).fjh());
        this.aal(this.cepl);
        this.cena = new kgb(sFGuiDarkfall, "Grid search", new SFPoint(this.ovt() - 16 - 240, n3), new SFSize(240, 30), 48);
        this.cena.aaj(nfb.ceud);
        this.cena.bew(true);
        this.aal(this.cena);
        this.cena.pen().aaa(true, this.ceqg);
        this.cepm = new lfp((kbr)sFGuiDarkfall, "Grid prev", new SFPoint(16, n5 += 36), new SFSize(90, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.ceua.fjh());
        this.aal(this.cepm);
        this.cepo = new SFComponentText(sFGuiDarkfall, "Grid page", new SFPoint(114, n5), new SFSize(140, 22), this.ceqd, "");
        this.aal(this.cepo);
        this.cepn = new lfp((kbr)sFGuiDarkfall, "Grid next", new SFPoint(262, n5), new SFSize(90, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.ceub.fjh());
        this.aal(this.cepn);
        this.cepp = new SFComponentText(sFGuiDarkfall, "Grid status", new SFPoint(16, n5 += 28), new SFSize(n4, 22), this.ceqc, "");
        this.aal(this.cepp);
        n2 = n5 += 28;
        n = Math.max(0, this.ovu() - n2);
        object = new SFSize(this.ovt(), n);
        this.cepq = new qgs(sFGuiDarkfall, "Grid text view", new SFPoint(0, n2), (SFSize)object);
        this.aal(this.cepq);
        if (this.eij(11)) {
            int n8 = Math.max(0, this.ovu() - n3);
            this.cepr = new qge(sFGuiDarkfall, "Crafting drill view", new SFPoint(0, n3), new SFSize(this.ovt(), n8));
            this.aal(this.cepr);
            this.cepr.bew(true);
        }
        this.cepm.pti().aaa(true, this.ceqe);
        this.cepn.pti().aaa(true, this.ceqf);
        this.ceph.aaa(this);
        this.uwv();
    }

    private boolean eij(int n) {
        for (int i = 0; i < this.cepi.length; ++i) {
            if (this.cepi[i] != n) continue;
            return true;
        }
        return false;
    }

    private boolean eik(int n) {
        return n == 11 && this.cepr != null;
    }

    void eil(int n) {
        boolean bl;
        boolean bl2;
        this.cept = n;
        this.assh = 0;
        for (bl2 = false; bl2 < this.cepj.length; bl2 += 1) {
            sjj.aaa(this.cepj[bl2], this.cepi[bl2] == n);
        }
        bl2 = this.eik(n);
        this.cepl.bew(bl2);
        this.cepm.bew(bl2);
        this.cepn.bew(bl2);
        this.cepo.bew(bl2);
        this.cepp.bew(bl2);
        this.cepq.bew(bl2);
        if (this.cepr != null) {
            this.cepr.bew(!bl2);
        }
        boolean bl3 = bl = !bl2 && this.eio(n);
        if (this.cena != null) {
            this.cena.bew(!bl);
            this.cena.setText("");
        }
        this.ceps = null;
        if (bl2) {
            this.cepr.ffo();
        } else {
            this.cepl.bdx(this.ein(n).fjh());
            this.cepp.bdx("");
            this.ceph.eip(n);
            if (this.eim(n)) {
                this.ceph.uwx();
            }
        }
    }

    @Override
    public void aac(qdy qdy2) {
        if (qdy2 == null) {
            return;
        }
        this.assh = qdy2.ceaw;
        this.cenu = qdy2.uud();
        if (!this.eim(this.cept)) {
            this.cepp.bdx(qdy2.ceat.length == 0 ? nfb.ceuc.fjh() : "");
        }
        this.cepq.aac(qdy2);
        this.uwv();
    }

    private boolean eim(int n) {
        return n == 1 || n == 9;
    }

    public void aad(qdy qdy2) {
        if (qdy2 == null || !this.eim(this.cept)) {
            return;
        }
        if (qdy2.ceat.length == 0 || qdy2.ceat[0].length < 3) {
            return;
        }
        this.cepp.bdx(nfb.cetg.aad(new nly(qdy2.ceat[0][0]), new nly(qdy2.ceat[0][1]), new nly(qdy2.ceat[0][2])).fjh());
    }

    private void uwv() {
        this.cepo.bdx(this.assh + 1 + " / " + Math.max(1, this.cenu));
        this.cepm.bga(this.assh <= 0);
        this.cepn.bga(this.assh + 1 >= this.cenu);
    }

    private nlg ein(int n) {
        switch (n) {
            case 1: {
                return nfb.cetb;
            }
            case 9: {
                return nfb.cetc;
            }
            case 2: {
                return nfb.cetd;
            }
            case 13: {
                return nfb.cete;
            }
            case 14: {
                return nfb.cetf;
            }
            case 3: {
                return nfb.ceth;
            }
            case 4: {
                return nfb.ceti;
            }
            case 11: {
                return nfb.cetj;
            }
            case 6: {
                return nfb.cetm;
            }
            case 10: {
                return nfb.cetl;
            }
            case 7: {
                return nfb.ceta;
            }
            case 5: {
                return nfb.cetk;
            }
            case 12: {
                return nfb.cetn;
            }
        }
        return nfb.cesz;
    }

    private boolean eio(int n) {
        return n == 1 || n == 9 || n == 2;
    }

    void uww() {
        if (!this.eio(this.cept)) {
            return;
        }
        String string = this.cena == null ? null : this.cena.getText();
        String string2 = string == null || string.trim().length() == 0 ? null : string.trim();
        this.ceph.aci(this.cept, string2);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ceph.initialize();
        this.cepg.axkj.rym().aaa(true, this.ceqh);
        if (this.cepr != null) {
            this.cepr.uwp();
        }
        this.eil(this.cept);
    }

    @Override
    public void cne() {
        super.cne();
        if (this.cepm != null) {
            this.cepm.pti().aaa(false, this.ceqe);
        }
        if (this.cepn != null) {
            this.cepn.pti().aaa(false, this.ceqf);
        }
        for (int i = 0; i < this.cepj.length && i < this.cepk.size(); ++i) {
            this.cepj[i].pti().aaa(false, (ndk)this.cepk.get(i));
        }
        this.cepg.axkj.rym().aaa(false, this.ceqh);
        this.ceph.abg();
        if (this.cepr != null) {
            this.cepr.uwq();
        }
    }
}

