// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lbl
extends kgd {
    private final lfk bbef = new lbm(this);
    private final lfk bbeg = new lbn(this);
    nkh bbeh = new nkh(204, 204, "gui/clan_window/bank_policy.dds", true, true);
    nkh bbei = new nkh(204, 204, "gui/clan_window/guard_policy.dds", true, true);
    SFComponentText azrs;
    SFComponentText bbej;
    kvo bbek;
    kvo bbel;
    private final lfi bbem;
    private final lfi bben;
    private final lfp bbeo;
    private int bbep;
    private int bbeq;
    private boolean bber;
    private final boolean bbes;
    private static final int bbet = 10;
    private SFComponentText bbeu;
    private SFComponentText bbev;
    private SFComponentText bbew;
    private SFComponentText bbex;
    private SFComponentText bbey;
    private let bbez;
    private let bbfa;
    private lfp bbfb;
    private lfp bbfc;
    private lfp bbfd;
    private SFComponentText bbfe;
    int bbff = 0;
    private final SFComponentText[] bbfg = new SFComponentText[10];
    private final SFComponentText[] bbfh = new SFComponentText[10];
    private final lfp[] bbfi = new lfp[10];
    final SFGUID[] bbfj = new SFGUID[10];
    private final ndk[] bbfk = new ndk[10];
    private final ndk bbfl = new lbo(this);
    private final ndk bbfm = new lbp(this);
    private final ndk bbfn = new lbq(this);
    private final ndk bbfo = new lbr(this);
    private final ndk bbfp = new lbs(this);
    private final ndk bbfq = new lbt(this);

    public lbl(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, boolean bl) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.bbes = bl;
        int n = 20;
        kwz kwz2 = new kwz(new kbp("Arial", 10, 800, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        int n2 = 204;
        int n3 = Math.max(sFSize.W - 360, 460);
        int n4 = Math.max(220, n3 - n2 - 16);
        this.azrs = new SFComponentText(sFGuiDarkfall, "text", new SFPoint(n2, n), new SFSize(n4, 50), kwz2, nfb.bsej.fjh());
        this.aal(this.azrs);
        this.bbek = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(0, n - 36), null, this.bbeh);
        this.aal(this.bbek);
        this.bbem = new lfi(sFGuiDarkfall, "options", new SFPoint(n2, n += this.azrs.ovu() + this.azrs.pqn()), new SFSize(n4, 24), jze.awkw);
        this.bbem.cdr(nfb.bsek.fjh());
        this.bbem.cdr(nfb.bsel.fjh());
        this.bbem.cdr(nfb.bsem.fjh());
        this.bbem.cdr(nfb.bsen.fjh());
        this.aal(this.bbem);
        this.bbep = sFGuiDarkfall.mfz().aofz.oam().kmb();
        this.bbem.dga(this.bbep);
        n = this.bbek.ovo() + this.bbek.ovu() + 75;
        this.bbej = new SFComponentText(sFGuiDarkfall, "text", new SFPoint(n2, n), new SFSize(450, 50), kwz2, nfb.bseo.fjh());
        this.aal(this.bbej);
        this.bbel = new kvo((kbr)sFGuiDarkfall, "tower sprite", new SFPoint(0, n), null, this.bbei);
        this.aal(this.bbel);
        this.bben = new lfi(sFGuiDarkfall, "options2", new SFPoint(n2, n += this.bbej.ovu() + this.bbej.pqn()), new SFSize(n4, 24), jze.awkw);
        this.bben.cdr(nfb.bsep.fjh());
        this.bben.cdr(nfb.bseq.fjh());
        this.bben.cdr(nfb.bser.fjh());
        this.aal(this.bben);
        this.bbeq = sFGuiDarkfall.mfz().aofz.oam().ofa();
        this.bben.dga(this.bbeq);
        this.bbeo = new lfp((kbr)sFGuiDarkfall, "refresh policies", new SFPoint(n2, n), new SFSize(120, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brso.fjh());
        this.aal(this.bbeo);
        if (bl) {
            this.bbeu = new SFComponentText(sFGuiDarkfall, "kos header", SFPoint.ZERO, new SFSize(sFSize.W - n2, 22), sFGuiDarkfall.awvu, nfb.bses.fjh());
            this.aal(this.bbeu);
            this.bbev = new SFComponentText(sFGuiDarkfall, "kos first label", SFPoint.ZERO, new SFSize(120, 18), sFGuiDarkfall.awvu, nfb.bsev.fjh());
            this.aal(this.bbev);
            this.bbew = new SFComponentText(sFGuiDarkfall, "kos last label", SFPoint.ZERO, new SFSize(120, 18), sFGuiDarkfall.awvu, nfb.bsew.fjh());
            this.aal(this.bbew);
            this.bbez = new let(sFGuiDarkfall, "kos first", SFPoint.ZERO, new SFSize(110, 26), sFGuiDarkfall.axag, 32);
            this.aal(this.bbez);
            this.bbfa = new let(sFGuiDarkfall, "kos last", SFPoint.ZERO, new SFSize(110, 26), sFGuiDarkfall.axag, 32);
            this.aal(this.bbfa);
            this.bbfb = new lfp((kbr)sFGuiDarkfall, "kos add", SFPoint.ZERO, new SFSize(80, 26), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bset.fjh());
            this.aal(this.bbfb);
            this.bbex = new SFComponentText(sFGuiDarkfall, "kos list first header", SFPoint.ZERO, new SFSize(110, 18), sFGuiDarkfall.awvu, nfb.bsev.fjh());
            this.aal(this.bbex);
            this.bbey = new SFComponentText(sFGuiDarkfall, "kos list last header", SFPoint.ZERO, new SFSize(110, 18), sFGuiDarkfall.awvu, nfb.bsew.fjh());
            this.aal(this.bbey);
            for (int i = 0; i < 10; ++i) {
                this.bbfg[i] = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(110, 22), sFGuiDarkfall.awvu, "");
                this.aal(this.bbfg[i]);
                this.bbfg[i].bew(true);
                this.bbfh[i] = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(110, 22), sFGuiDarkfall.awvu, "");
                this.aal(this.bbfh[i]);
                this.bbfh[i].bew(true);
                this.bbfi[i] = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(80, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bseu.fjh());
                this.aal(this.bbfi[i]);
                this.bbfi[i].bew(true);
                int n5 = i;
                this.bbfk[i] = new lbu(this, n5);
            }
            this.bbfc = new lfp((kbr)sFGuiDarkfall, "kos prev", SFPoint.ZERO, new SFSize(36, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "<");
            this.aal(this.bbfc);
            this.bbfc.bew(true);
            this.bbfe = new SFComponentText(sFGuiDarkfall, "kos page", SFPoint.ZERO, new SFSize(110, 22), sFGuiDarkfall.awwd, "");
            this.aal(this.bbfe);
            this.bbfe.bew(true);
            this.bbfd = new lfp((kbr)sFGuiDarkfall, "kos next", SFPoint.ZERO, new SFSize(36, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, ">");
            this.aal(this.bbfd);
            this.bbfd.bew(true);
        }
        this.psw();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        if (this.bbes) {
            ((SFGuiDarkfall)this.axfv).mfz().aofz.odg();
            this.psx();
        }
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    @Override
    public SFSize aad(SFSize sFSize) {
        this.psw();
        return super.aad(sFSize);
    }

    private void por() {
        if (this.bber) {
            SFManagerForCharacter sFManagerForCharacter = ((SFGuiDarkfall)this.axfv).mfz().aofz;
            sFManagerForCharacter.dcb(this.bbep);
            sFManagerForCharacter.dcc(this.bbeq);
            this.bber = false;
        }
    }

    private void psw() {
        int n = 20;
        int n2 = 204;
        int n3 = Math.max(this.ovl().W - 360, 460);
        int n4 = Math.max(220, n3 - n2 - 16);
        this.azrs.ahl(n2, n);
        this.azrs.aak(new SFSize(n4, 50));
        this.bbek.ahl(0, n - 36);
        this.bbem.ahl(n2, n += this.azrs.ovu() + this.azrs.pqn());
        n = this.bbek.ovo() + this.bbek.ovu() + 75;
        this.bbej.ahl(n2, n);
        this.bbej.aak(new SFSize(n4, 50));
        this.bbel.ahl(0, n);
        this.bben.ahl(n2, n += this.bbej.ovu() + this.bbej.pqn());
        this.bbeo.ahl(n2, this.bben.ovo() + this.bben.ovu() + 20);
        if (!this.bbes) {
            return;
        }
        int n5 = Math.max(300, this.ovl().W - n3 - 20);
        int n6 = 24;
        this.bbeu.ahl(n3, n6);
        this.bbeu.aak(new SFSize(n5, 22));
        this.bbev.ahl(n3, n6 += 30);
        this.bbew.ahl(n3 + 116, n6);
        this.bbez.ahl(n3, n6 += 20);
        this.bbfa.ahl(n3 + 116, n6);
        this.bbfb.ahl(n3 + 232, n6);
        this.bbex.ahl(n3, n6 += 36);
        this.bbey.ahl(n3 + 116, n6);
        n6 += 20;
        for (int i = 0; i < 10; ++i) {
            this.bbfg[i].ahl(n3, n6);
            this.bbfg[i].aak(new SFSize(110, 22));
            this.bbfh[i].ahl(n3 + 116, n6);
            this.bbfh[i].aak(new SFSize(110, 22));
            this.bbfi[i].ahl(n3 + 232, n6);
            n6 += 26;
        }
        this.bbfc.ahl(n3, n6 += 6);
        this.bbfe.ahl(n3 + 44, n6);
        this.bbfd.ahl(n3 + 160, n6);
    }

    void psx() {
        int n;
        SFManagerForCharacter sFManagerForCharacter = ((SFGuiDarkfall)this.axfv).mfz().aofz;
        SFGUID[] sFGUIDArray = sFManagerForCharacter.odi();
        String[] stringArray = sFManagerForCharacter.odj();
        String[] stringArray2 = sFManagerForCharacter.odk();
        int n2 = sFGUIDArray != null ? sFGUIDArray.length : 0;
        int n3 = 100;
        this.bbeu.bdx(nfb.bses.fjh() + " (" + n2 + " / 100)");
        this.bbfb.bga(n2 >= 100);
        int n4 = (n2 + 10 - 1) / 10;
        if (n4 < 1) {
            n4 = 1;
        }
        if (this.bbff >= n4) {
            this.bbff = n4 - 1;
        }
        if (this.bbff < 0) {
            this.bbff = 0;
        }
        int n5 = this.bbff * 10;
        for (n = 0; n < 10; ++n) {
            int n6 = n5 + n;
            if (n6 < n2) {
                String string;
                String string2 = stringArray != null && n6 < stringArray.length && stringArray[n6] != null ? stringArray[n6] : "";
                String string3 = string = stringArray2 != null && n6 < stringArray2.length && stringArray2[n6] != null ? stringArray2[n6] : "";
                if (string2.length() == 0 && string.length() == 0) {
                    string2 = "(unknown)";
                }
                this.bbfg[n].bdx(string2);
                this.bbfh[n].bdx(string);
                this.bbfj[n] = sFGUIDArray[n6];
                this.bbfg[n].bew(false);
                this.bbfh[n].bew(false);
                this.bbfi[n].bew(false);
                continue;
            }
            this.bbfj[n] = null;
            this.bbfg[n].bew(true);
            this.bbfh[n].bew(true);
            this.bbfi[n].bew(true);
        }
        n = n4 > 1 ? 1 : 0;
        this.bbfc.bew(n == 0);
        this.bbfd.bew(n == 0);
        this.bbfe.bew(n == 0);
        if (n != 0) {
            this.bbfe.bdx(this.bbff + 1 + " / " + n4);
            this.bbfc.bga(this.bbff == 0);
            this.bbfd.bga(this.bbff >= n4 - 1);
        }
    }

    void psy() {
        SFManagerForCharacter sFManagerForCharacter = ((SFGuiDarkfall)this.axfv).mfz().aofz;
        String string = this.bbez.pvj().mvl();
        String string2 = this.bbfa.pvj().mvl();
        sFManagerForCharacter.abk(string, string2);
        this.bbez.pvj().bao("");
        this.bbfa.pvj().bao("");
    }

    void dib(int n) {
        if (n == this.bbep) {
            return;
        }
        this.bbep = n;
        this.bber = true;
        this.por();
    }

    void dic(int n) {
        if (n == this.bbeq) {
            return;
        }
        this.bbeq = n;
        this.bber = true;
        this.por();
    }

    void psz() {
        SFManagerForCharacter sFManagerForCharacter = ((SFGuiDarkfall)this.axfv).mfz().aofz;
        if (sFManagerForCharacter.oam() == null) {
            return;
        }
        this.bbep = sFManagerForCharacter.oam().kmb();
        this.bbeq = sFManagerForCharacter.oam().ofa();
        this.bbem.dga(this.bbep);
        this.bben.dga(this.bbeq);
    }

    private void bal(boolean bl) {
        this.bbem.pvq().aaa(bl, this.bbef);
        this.bben.pvq().aaa(bl, this.bbeg);
        this.bbeo.pti().aaa(bl, this.bbfp);
        SFManagerForCharacter sFManagerForCharacter = ((SFGuiDarkfall)this.axfv).mfz().aofz;
        sFManagerForCharacter.oef().aaa(bl, this.bbfq);
        if (this.bbes) {
            sFManagerForCharacter.odh().aaa(bl, this.bbfl);
            this.bbfb.pti().aaa(bl, this.bbfm);
            this.bbfc.pti().aaa(bl, this.bbfn);
            this.bbfd.pti().aaa(bl, this.bbfo);
            for (int i = 0; i < 10; ++i) {
                this.bbfi[i].pti().aaa(bl, this.bbfk[i]);
            }
        }
    }
}

