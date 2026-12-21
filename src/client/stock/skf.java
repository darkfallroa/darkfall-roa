// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class skf
extends kgd
implements sko {
    private final SFGuiDarkfall cwlj;
    final skm cwlk;
    private final lfp cwll;
    private final lfp cwlm;
    private final lfp[] cwln;
    private final lfp[] cwlo;
    private final SFComponentText cwlp;
    private final SFComponentText cwlq;
    private final lfp cwlr;
    private final lfp cwls;
    private final SFComponentText cwlt;
    private final qgs cwlu;
    private final List cwlv = new ArrayList();
    private final List cwlw = new ArrayList();
    int assh = 0;
    int cenu = 1;
    private static final int[] cwlx = new int[]{0, 1, 2, 3};
    private static final int[] cwly = new int[]{-1, SFRaceAlliance.ALFAR.ordinal(), SFRaceAlliance.WOLF.ordinal(), SFRaceAlliance.HUMAN.ordinal()};
    private static final float[] cwlz = new float[]{0.6f, 2.4f, 1.0f, 0.8f, 0.8f, 0.9f, 0.9f};
    private static final float[] cwma = new float[]{2.2f, 1.0f, 0.8f, 0.8f, 0.9f, 0.9f, 0.8f};
    private static final int cwmb = 16;
    private static final int cwmc = 8;
    private static final int cwmd = 4;
    private static final int cwme = 22;
    private static final int cwmf = 6;
    private static final int cwmg = 90;
    private static final int cwmh = 140;
    private final kwy cwmi = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cwmj = new kwz(new kbp("Arial", 11, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);

    public skf(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        int n;
        this.cwlj = sFGuiDarkfall;
        this.cwlk = new skm();
        int n2 = Math.max(0, this.ovt() - 32);
        int n3 = 8;
        int n4 = Math.max(60, (n2 - 4) / 2);
        this.cwll = this.aaa("Faction war alliances", 16, n3, n4, nfb.cygm.fjh(), new skg(this));
        this.cwlm = this.aaa("Faction war players", 16 + n4 + 4, n3, n4, nfb.cygn.fjh(), new skh(this));
        n3 += 28;
        String[] stringArray = new String[]{nfb.cygo.fjh(), nfb.cygp.fjh(), nfb.cygq.fjh(), nfb.cygr.fjh()};
        this.cwln = new lfp[cwlx.length];
        int n5 = Math.max(60, (n2 - (cwlx.length - 1) * 4) / cwlx.length);
        for (int i = 0; i < cwlx.length; ++i) {
            n = cwlx[i];
            this.cwln[i] = this.aaa("Faction war period " + n, 16 + i * (n5 + 4), n3, n5, stringArray[i], new ski(this, n));
        }
        n3 += 28;
        String[] stringArray2 = new String[]{nfb.cygs.fjh(), SFRaceAlliance.ALFAR.getDisplayUtterance().fjh(), SFRaceAlliance.WOLF.getDisplayUtterance().fjh(), SFRaceAlliance.HUMAN.getDisplayUtterance().fjh()};
        this.cwlo = new lfp[cwly.length];
        n = Math.max(60, (n2 - (cwly.length - 1) * 4) / cwly.length);
        for (int i = 0; i < cwly.length; ++i) {
            int n6 = cwly[i];
            this.cwlo[i] = this.aaa("Faction war alliance " + n6, 16 + i * (n + 4), n3, n, stringArray2[i], new skj(this, n6));
        }
        this.cwlp = new SFComponentText(sFGuiDarkfall, "Faction war standing", new SFPoint(16, n3 += 28), new SFSize(n2, 22), this.cwmi, "");
        this.aal(this.cwlp);
        this.cwlq = new SFComponentText(sFGuiDarkfall, "Faction war rank", new SFPoint(16, n3 += 28), new SFSize(n2, 22), this.cwmi, "");
        this.aal(this.cwlq);
        this.cwlr = this.aaa("Faction war prev", 16, n3 += 28, 90, nfb.ceua.fjh(), new skk(this));
        this.cwlt = new SFComponentText(sFGuiDarkfall, "Faction war page", new SFPoint(114, n3), new SFSize(140, 22), this.cwmj, "");
        this.aal(this.cwlt);
        this.cwls = this.aaa("Faction war next", 262, n3, 90, nfb.ceub.fjh(), new skl(this));
        this.cwlu = new qgs(sFGuiDarkfall, "Faction war grid", new SFPoint(0, n3 += 28), new SFSize(this.ovt(), Math.max(0, this.ovu() - n3)));
        this.aal(this.cwlu);
        this.cwlk.aaa(this);
        this.ype();
    }

    private lfp aaa(String string, int n, int n2, int n3, String string2, ndk ndk2) {
        lfp lfp2 = new lfp((kbr)this.cwlj, string, new SFPoint(n, n2), new SFSize(n3, 22), SFControlButton$Mode.Click, this.cwlj.awyx, string2);
        this.aal(lfp2);
        lfp2.pti().aaa(true, ndk2);
        this.cwlv.add(lfp2);
        this.cwlw.add(ndk2);
        return lfp2;
    }

    void ype() {
        int n;
        boolean bl = this.cwlk.ypf();
        sjj.aaa(this.cwll, !bl);
        sjj.aaa(this.cwlm, bl);
        for (n = 0; n < this.cwln.length; ++n) {
            sjj.aaa(this.cwln[n], cwlx[n] == this.cwlk.ypg());
        }
        for (n = 0; n < this.cwlo.length; ++n) {
            this.cwlo[n].bew(!bl);
            sjj.aaa(this.cwlo[n], cwly[n] == this.cwlk.yph());
        }
        this.cwlr.bew(!bl);
        this.cwls.bew(!bl);
        this.cwlt.bew(!bl);
        this.assh = 0;
        this.cenu = 1;
        this.uwv();
    }

    @Override
    public void aag(qdy qdy2) {
        if (qdy2 == null) {
            return;
        }
        this.assh = qdy2.ceaw;
        this.cenu = qdy2.uud();
        this.cwlu.aar(qdy2.cear == 17 ? cwlz : cwma);
        this.cwlu.aac(qdy2);
        this.uwv();
    }

    @Override
    public void aah(qdy qdy2) {
        if (qdy2 == null || qdy2.ceat.length == 0 || qdy2.ceat[0] == null || qdy2.ceat[0].length < 6) {
            this.cwlp.bdx(nfb.cygu.fjh());
            return;
        }
        String[] stringArray = qdy2.ceat[0];
        this.cwlp.bdx(nfb.cygt.aad(new nly(stringArray[0]), new nly(stringArray[5]), new nly(stringArray[1]), new nly(stringArray[2])).fjh());
    }

    @Override
    public void aai(qdy qdy2) {
        String[] stringArray = qdy2 == null || qdy2.ceat.length == 0 ? null : qdy2.ceat[0];
        switch (riz.aco(stringArray)) {
            case 2: {
                this.cwlq.bdx(nfb.cygv.aad(new nly(stringArray[0]), new nly(stringArray[1]), new nly(stringArray[2]), new nly(stringArray[3]), new nly(stringArray[4]), new nly(stringArray[6])).fjh());
                break;
            }
            case 3: {
                this.cwlq.bdx(nfb.cygw.aad(new nly(stringArray[0]), new nly(stringArray[1]), new nly(stringArray[2]), new nly(stringArray[3]), new nly(stringArray[6])).fjh());
                break;
            }
            case 1: {
                int n;
                try {
                    n = Math.max(0, Integer.parseInt(stringArray[4].trim()) - Integer.parseInt(stringArray[3].trim()));
                }
                catch (RuntimeException runtimeException) {
                    this.cwlq.bdx("");
                    break;
                }
                this.cwlq.bdx(nfb.cygx.aad(new nly(String.valueOf(n)), new nly(stringArray[5]), new nly(stringArray[6])).fjh());
                break;
            }
            default: {
                this.cwlq.bdx("");
            }
        }
    }

    private void uwv() {
        this.cwlt.bdx(this.assh + 1 + " / " + Math.max(1, this.cenu));
        this.cwlr.bga(this.assh <= 0);
        this.cwls.bga(this.assh + 1 >= this.cenu);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.cwlk.initialize();
        this.cwlk.imx();
    }

    @Override
    public void cne() {
        super.cne();
        for (int i = 0; i < this.cwlv.size(); ++i) {
            ((lfp)this.cwlv.get(i)).pti().aaa(false, (ndk)this.cwlw.get(i));
        }
        this.cwlk.abg();
    }
}

