// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class slz
extends kay {
    public static final int cwzv = 260;
    public static final int cwzw = 192;
    private static final int cwzx = 100;
    private static final int cwzy = 28;
    private static final nkh cwzz = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    private static final SFColorRGBA cxaa = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.55f);
    private static final SFColorRGBA cxab = new SFColorRGBA(1.0f, 0.15f, 0.1f, 1.0f);
    private static final SFColorRGBA cxac = jze.awkw.newShiftedBy(new SFColorRGBA(0.2f, 0.2f, 0.2f, 1.0f));
    private final kyp cxad = new kyp(new kbp("Arial", 12, 800, false), jze.awlm, cxac, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false, new SFSize(1, 1));
    private final kyp cxae = new kyp(new kbp("Arial", 10, 800, false), jze.awkw, cxac, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false, new SFSize(1, 1));
    private final kyp cxaf = new kyp(new kbp("Arial", 10, 800, false), jze.awly, cxac, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false, new SFSize(1, 1));
    private final kyp cxag = new kyp(new kbp("Arial", 10, 800, false), jze.awkw, cxac, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false, new SFSize(1, 1));
    private final ndk bbcs = new sma(this);
    private final ndk cxah = new smb(this);
    private final SFGuiDarkfall cxai;
    private final sgo cxaj;
    private final kyo cxak;
    private final kyo cxal;
    private final kyo cxam;
    private final iuk cxan;
    private final kyo cxao;
    private final kyo cxap;
    private final kvo[] cxaq = new kvo[3];
    private final kyo[] cxar = new kyo[3];
    private final iuk[] cxas = new iuk[3];
    private final SFColorRGBA[] cxat = new SFColorRGBA[3];
    private final SFColorRGBA[] cxau = new SFColorRGBA[3];
    private final boolean[] cxav = new boolean[3];
    private int cxaw = -1;
    private long cxax = -1L;
    private boolean cxay = false;
    private static final rri cxaz = slz::afh;

    public slz(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(260, 192));
        this.cxai = sFGuiDarkfall;
        this.cxaj = sFGuiDarkfall.mfz().crko;
        kvo kvo2 = new kvo((kbr)this.cxai, null, new SFPoint(0, 0), new SFSize(260, 192), cwzz);
        kvo2.abw(cxaa);
        this.aal(kvo2);
        this.cxak = this.aaa(new SFPoint(0, 2), new SFSize(260, 18), this.cxad, "Rune Conquest Title");
        this.cxal = this.aaa(new SFPoint(0, 20), new SFSize(260, 14), this.cxae, "Rune Conquest Owner");
        this.cxam = this.aaa(new SFPoint(0, 34), new SFSize(260, 14), this.cxae, "Rune Conquest Phase");
        ium ium2 = new ium(cwzz, sjj.cwcx, cwzz, sjj.cwby);
        this.cxan = new iuk(this.cxai, null, new SFPoint(10, 52), new SFSize(240, 10), ium2, 0.0f, 1.0f, 1.0f, nly.bube);
        this.aal(this.cxan);
        this.cxan.abh(0.0f, 1.0f);
        this.cxao = this.aaa(new SFPoint(0, 64), new SFSize(260, 14), this.cxae, "Rune Conquest Stability Text");
        this.cxap = this.aaa(new SFPoint(0, 78), new SFSize(260, 14), this.cxaf, "Rune Conquest Drainer");
        for (int i = 0; i < 3; ++i) {
            int n = 100 + i * 28;
            this.cxaq[i] = new kvo((kbr)this.cxai, null, new SFPoint(10, n), new SFSize(14, 14), cwzz);
            this.aal(this.cxaq[i]);
            this.cxar[i] = this.aaa(new SFPoint(30, n - 3), new SFSize(118, 20), this.cxag, "Rune Altar Name " + i);
            this.cxas[i] = new iuk(this.cxai, null, new SFPoint(150, n + 3), new SFSize(100, 8), ium2, 0.0f, 1.0f, 0.0f, nly.bube);
            this.aal(this.cxas[i]);
            this.cxas[i].abh(0.0f, 1.0f);
        }
        this.bal(true);
        this.eeq();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    private kyo aaa(SFPoint sFPoint, SFSize sFSize, kyp kyp2, String string) {
        kyo kyo2 = new kyo(this.cxai, null, sFPoint, sFSize, kyp2, "");
        this.aal(kyo2);
        return kyo2;
    }

    private static String afh(int n) {
        String string;
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(n);
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return null;
        }
        nmc nmc2 = sFRaceAlliance.getDisplayUtterance();
        try {
            string = nmc2.fjh();
        }
        catch (RuntimeException runtimeException) {
            return null;
        }
        return string == null || string.length() == 0 || string.equals(nmc2.ysb()) ? null : string;
    }

    void eeq() {
        rqk rqk2 = this.cxaj.ymr();
        this.cxaw = -1;
        this.cxax = -1L;
        if (rqk2 == null || rqk2.xmp() == null) {
            this.cxak.bdy("");
            this.cxal.bdy("");
            this.cxam.bdy("");
            this.cxao.bdy("");
            this.cxap.bdy("");
            for (int i = 0; i < 3; ++i) {
                this.cxar[i].bdy("");
                this.cxas[i].ahn(0.0);
                this.cxav[i] = false;
            }
            return;
        }
        rqy rqy2 = rqk2.xmp();
        String string = rql.cpxg.fjh();
        String string2 = rql.cpxh.fjh();
        this.cxak.bdy(rql.cpww.aad(new nly(rqk2.kvb())).fjh());
        String string3 = rrh.aaa(rqy2, rqy2.xox(), string, string2, cxaz);
        this.cxal.bdy(rql.cpxb.aad(new nly(string3)).fjh());
        int n = rqy2.xov();
        if (n != 0) {
            this.cxap.bdy(rql.cpxe.aad(new nly(rrh.aaa(rqy2, n, string, string2, cxaz))).fjh());
        } else {
            this.cxap.bdy("");
        }
        this.cxay = false;
        this.cxan.nmx().abw(slz.aaf(rqy2));
        for (int i = 0; i < 3; ++i) {
            int n2 = rqy2.fjl(i);
            String string4 = rrh.aaa(rqy2, n2, string, string2, cxaz);
            this.cxar[i].bdy(rql.cpxf.aad(new nly(String.valueOf(rpn.fia(i))), new nly(string4)).fjh());
            this.cxat[i] = slz.aat(rpk.aab(rqy2.fjp(i)));
            this.cxaq[i].abw(this.cxat[i]);
            int n3 = rqy2.fjm(i);
            this.cxau[i] = slz.aat(rpk.aab(rqy2.fjq(i)));
            this.cxas[i].nmx().abw(this.cxau[i]);
            this.cxas[i].ahn(n3 == 0 ? 0.0 : (double)rrh.apq(rqy2.fhv(i), 100));
            this.cxav[i] = rqy2.fjn(i);
        }
        this.tick();
    }

    void tick() {
        int n;
        double d;
        double d2;
        long l;
        rqk rqk2 = this.cxaj.ymr();
        if (rqk2 == null || rqk2.xmp() == null) {
            return;
        }
        rqy rqy2 = rqk2.xmp();
        long l2 = System.currentTimeMillis();
        int n2 = rqk2.afs(l2);
        if (n2 != this.cxaw) {
            this.cxaw = n2;
            nly nly2 = new nly(rrh.fkb(n2));
            if (rqy2.xow()) {
                this.cxam.bdy(rql.cpxa.aad(nly2).fjh());
            } else if (rqy2.ele() == 1) {
                this.cxam.bdy(rql.cpwx.aad(nly2).fjh());
            } else if (rqy2.ele() == 3) {
                this.cxam.bdy(rql.cpwz.aad(nly2).fjh());
            } else {
                this.cxam.bdy(rql.cpwy.aad(nly2).fjh());
            }
        }
        if ((l = Math.max(0L, Math.round(d2 = rqk2.aft(l2)))) != this.cxax) {
            this.cxax = l;
            d = rqy2.xow() ? 0.0 : rqy2.xpc();
            n = rrh.aaa(rqy2.ele(), d2, rqy2.xpa(), rqy2.xpb()) ? 1 : 0;
            this.cxao.bdy((n != 0 ? rql.cpxd : rql.cpxc).aad(new nly(rrh.aoe(d2)), new nly(Integer.toString(n != 0 ? rqy2.xpb() : rqy2.xpa())), new nly(rrh.aod(d))).fjh());
            this.cxan.ahn(rrh.aae(d2, rqy2.xpa()));
            if (n != this.cxay) {
                this.cxay = n;
                this.cxan.nmx().abw(n != 0 ? slz.aat(rrh.cqhm) : slz.aaf(rqy2));
            }
        }
        d = Math.abs(Math.sin(this.cxai.axkj.ryj() * 5.0));
        for (n = 0; n < 3; ++n) {
            if (!this.cxav[n] || this.cxat[n] == null || this.cxau[n] == null) continue;
            this.cxaq[n].abw(SFColorRGBA.newLerp(this.cxat[n], cxab, (float)d));
            this.cxas[n].nmx().abw(SFColorRGBA.newLerp(this.cxau[n], cxab, (float)d));
        }
    }

    private static SFColorRGBA aaf(rqy rqy2) {
        int n = rqy2.xov();
        return slz.aat(rpk.aab(n != 0 ? rqy2.fjo(n) : rqy2.xnn()));
    }

    private static SFColorRGBA aat(float[] fArray) {
        return new SFColorRGBA(fArray[0], fArray[1], fArray[2], 1.0f);
    }

    private void bal(boolean bl) {
        this.cxai.axkj.rym().aaa(bl, this.bbcs);
        this.cxaj.vtd().aaa(bl, this.cxah);
    }
}

