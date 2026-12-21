// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qay
extends jyp {
    private static final int ccul = 4;
    private static final int ccum = 4;
    private static final long ccun = 3600L;
    private static final long ccuo = 7200L;
    private static final String[] ccup = new String[]{"gui//effects//ef_clan_negative_effect_protection.dds", "gui//effects//ef_clan_health_gain.dds", "gui//effects//ef_clan_stamina_gain.dds", "gui//effects//ef_clan_mana_gain.dds"};
    private static final int ccuq = 44;
    private static final int ccur = 24;
    private static final int ccus = 64;
    private final SFGuiDarkfall ccut;
    private final qas ccuu;
    private final nkh[] ccuv = new nkh[4];
    private final Color ccuw = new Color(235, 191, 92);
    private final Color ccux = new Color(120, 205, 120);
    private final Color ccuy = new Color(165, 155, 135);
    private final Color ccuz = new Color(245, 215, 140);
    private final kbp ccva = new kbp("Arial", 11, 800, false);
    private final kbp ccvb = new kbp("Arial", 10, 800, false);
    private final kbp ccvc = new kbp("Arial", 9, 800, false);
    private final kbp ccvd = new kbp("Arial", 9, 800, false);
    private final kwy ccve = new kwz(this.ccvc, new SFColorRGBA(this.ccuy), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy ccvf = new kwz(this.ccva, new SFColorRGBA(this.ccuz), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ccvg = new kwz(this.ccvb, new SFColorRGBA(this.ccuw), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ccvh = new kwz(this.ccvc, new SFColorRGBA(this.ccux), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy ccvi = new kwz(this.ccvc, new SFColorRGBA(this.ccux), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy ccvj = new kwz(this.ccvc, new SFColorRGBA(this.ccuw), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy ccvk = new kwz(this.ccvc, new SFColorRGBA(this.ccuy), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final kwy ccvl = new kwz(this.ccvb, new SFColorRGBA(this.ccuw), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ccvm = new kwz(this.ccvc, new SFColorRGBA(this.ccuw), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ccvn = new kwz(this.ccvc, new SFColorRGBA(this.ccux), SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ccvo = new kwz(this.ccvc, new SFColorRGBA(this.ccuw), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ccvp = new kwz(this.ccvd, new SFColorRGBA(this.ccuy), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
    private final kwy ccvq = new kwz(this.ccvd, new SFColorRGBA(this.ccuy), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final SFColorRGBA ccvr = new SFColorRGBA(new Color(120, 120, 120));
    private SFComponentText ccvs;
    private final kvo[] ccvt = new kvo[4];
    private final SFComponentText[] ccvu = new SFComponentText[4];
    private final SFComponentText[] ccvv = new SFComponentText[4];
    private final SFComponentText[] ccvw = new SFComponentText[4];
    private final lfp[] ccvx = new lfp[4];
    private SFComponentText ccvy;
    private SFComponentText ccvz;
    private final kvo[] ccwa = new kvo[4];
    private final SFComponentText[] ccwb = new SFComponentText[4];
    private final SFComponentText[] ccwc = new SFComponentText[4];
    private SFComponentText ccwd;
    private SFComponentText ccwe;
    private SFComponentText ccwf;
    private lfp ccwg;
    private final boolean[] ccwh = new boolean[4];
    private int ccwi = 0;
    private final ndk ccwj = new qaz(this);
    private final ndq ccwk = new qba(this);

    public qay(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "CITY_BUFFS", 20, null, sFGuiDarkfall.annr.cctg, sFGuiDarkfall.aae(sFGuiDarkfall.annr.ccte, sFGuiDarkfall.annr.cctg), false);
        this.ccut = sFGuiDarkfall;
        this.ccuu = sFGuiDarkfall.mfz().cctp;
        for (int i = 0; i < 4; ++i) {
            this.ccuv[i] = new nkh(64, 64, ccup[i], true, true);
        }
    }

    void efi(int n) {
        if (n >= 0 && n < 4 && this.ccwh[n]) {
            this.ccuu.efh(1 << n);
        }
    }

    void umm() {
        if (this.ccwi != 0) {
            this.ccuu.efh(this.ccwi);
        }
    }

    private String efj(int n) {
        switch (n) {
            case 0: {
                return nfb.cdbz.fjh();
            }
            case 1: {
                return nfb.cdca.fjh();
            }
            case 2: {
                return nfb.cdcb.fjh();
            }
            case 3: {
                return nfb.cdcc.fjh();
            }
        }
        return "";
    }

    private String efk(int n) {
        switch (n) {
            case 0: {
                return nfb.cdcd.fjh();
            }
            case 1: {
                return nfb.cdce.fjh();
            }
            case 2: {
                return nfb.cdcf.fjh();
            }
            case 3: {
                return nfb.cdcg.fjh();
            }
        }
        return "";
    }

    private String efl(int n) {
        switch (n) {
            case 0: {
                return nfb.cdch.fjh();
            }
            case 1: {
                return nfb.cdci.fjh();
            }
            case 2: {
                return nfb.cdcj.fjh();
            }
            case 3: {
                return nfb.cdck.fjh();
            }
        }
        return "";
    }

    private String efm(int n) {
        return nfb.cdby.aad(new nls(n / 60)).fjh();
    }

    @Override
    public void ora() {
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        this.mfl().aah(nfb.cdbb);
        int n7 = this.ost().ovt();
        int n8 = this.ost().ovu();
        int n9 = 8;
        int n10 = 30;
        int n11 = 36;
        int n12 = (int)((float)n7 * 0.62f);
        int n13 = n12 + 14;
        int n14 = n7 - n13 - 8;
        int n15 = 52;
        int n16 = 100;
        int n17 = 30;
        int n18 = 150;
        this.ccvs = new SFComponentText(this.ccut, "citybuff subtitle", new SFPoint(8, 0), new SFSize(n7 - 16, 30), this.ccve, nfb.cxwc.fjh());
        this.aah(this.ccvs);
        int n19 = 64;
        for (n6 = 0; n6 < 4; ++n6) {
            n5 = 36 + n6 * 52;
            n4 = n5 + 4;
            n3 = n12 - 100 - 8;
            n2 = n5 + 11;
            n = n3 - 150 - 8;
            int n20 = n - 64 - 10;
            this.ccvt[n6] = new kvo((kbr)this.ccut, null, new SFPoint(8, n4), new SFSize(44, 44), this.ccuv[n6]);
            this.aah(this.ccvt[n6]);
            this.ccvu[n6] = new SFComponentText(this.ccut, "citybuff name " + n6, new SFPoint(64, n5 + 6), new SFSize(n20, 20), this.ccvg, this.efj(n6));
            this.aah(this.ccvu[n6]);
            this.ccvv[n6] = new SFComponentText(this.ccut, "citybuff effect " + n6, new SFPoint(64, n5 + 26), new SFSize(n20, 20), this.ccvh, this.efl(n6));
            this.aah(this.ccvv[n6]);
            this.ccvw[n6] = new SFComponentText(this.ccut, "citybuff status " + n6, new SFPoint(n, n5 + 6), new SFSize(150, 40), this.ccvj, "");
            this.aah(this.ccvw[n6]);
            this.ccvx[n6] = new lfp((kbr)this.ccut, null, new SFPoint(n3, n2), new SFSize(100, 30), SFControlButton$Mode.Click, this.ccut.awyx, nfb.cdbn.fjh());
            this.ccvx[n6].pti().aaa(true, new qbb(this, n6));
            this.aah(this.ccvx[n6]);
        }
        this.ccvy = new SFComponentText(this.ccut, "citybuff active header", new SFPoint(n13, 36), new SFSize(n14, 22), this.ccvf, nfb.cdbs.fjh());
        this.aah(this.ccvy);
        this.ccvz = new SFComponentText(this.ccut, "citybuff active count", new SFPoint(n13, 60), new SFSize(n14, 20), this.ccvl, "");
        this.aah(this.ccvz);
        n6 = 86;
        n5 = 26;
        n4 = 54;
        for (n3 = 0; n3 < 4; ++n3) {
            n2 = n6 + n3 * 26;
            this.ccwa[n3] = new kvo((kbr)this.ccut, null, new SFPoint(n13, n2 + 1), new SFSize(24, 24), this.ccuv[0]);
            this.aah(this.ccwa[n3]);
            this.ccwb[n3] = new SFComponentText(this.ccut, "citybuff entry name " + n3, new SFPoint(n13 + 24 + 8, n2), new SFSize(n14 - 24 - 8 - 54, 20), this.ccvm, "");
            this.aah(this.ccwb[n3]);
            this.ccwc[n3] = new SFComponentText(this.ccut, "citybuff entry time " + n3, new SFPoint(n13 + n14 - 54, n2), new SFSize(54, 20), this.ccvn, "");
            this.aah(this.ccwc[n3]);
        }
        n3 = n6 + 104 + 12;
        this.ccwd = new SFComponentText(this.ccut, "citybuff vault", new SFPoint(n13, n3), new SFSize(n14, 20), this.ccvo, "");
        this.aah(this.ccwd);
        this.ccwe = new SFComponentText(this.ccut, "citybuff rules", new SFPoint(n13, n3 + 20), new SFSize(n14, 40), this.ccvp, nfb.cdbu.aad(new nls(60), new nls(120)).fjh());
        this.aah(this.ccwe);
        n2 = 170;
        n = 34;
        this.ccwg = new lfp((kbr)this.ccut, null, new SFPoint(n7 - 170 - 8, n8 - 34 - 8), new SFSize(170, 34), SFControlButton$Mode.Click, this.ccut.awyx, nfb.cdbo.fjh());
        this.ccwg.pti().aaa(true, this.ccwj);
        this.aah(this.ccwg);
        this.ccwf = new SFComponentText(this.ccut, "citybuff footer", new SFPoint(8, n8 - 26), new SFSize(n12, 18), this.ccvq, nfb.cdbv.fjh());
        this.aah(this.ccwf);
        if (this.ccuu.umi() != null) {
            this.aac(this.ccuu.umi());
        }
    }

    void aac(qac qac2) {
        int n;
        int n2;
        int n3;
        if (this.ccvs == null) {
            return;
        }
        this.ccwd.bdx(nfb.cxwd.aad(new nls(qac2.ccqw)).fjh());
        this.ccwi = 0;
        for (n3 = 0; n3 < 4; ++n3) {
            boolean bl;
            n2 = qac2.ccqt[n3];
            n = qac2.ccqu[n3];
            this.ccwh[n3] = bl = n2 != 0 && qac2.ccqx && (long)n <= 3600L && qac2.ccqw >= qac2.ccqv[n3];
            if (bl) {
                this.ccwi |= 1 << n3;
            }
            if (n2 == 0) {
                this.ccvw[n3].aab(this.ccvk);
                this.ccvw[n3].bdx(nfb.cdbw.aad(new nly(this.efk(n3))).fjh());
            } else if (n > 0) {
                this.ccvw[n3].aab(this.ccvi);
                this.ccvw[n3].bdx(nfb.cdbm.aad(new nls(n / 60)).fjh());
            } else {
                this.ccvw[n3].aab(this.ccvj);
                this.ccvw[n3].bdx(nfb.cxwe.aad(new nls(qac2.ccqv[n3])).fjh());
            }
            this.ccvx[n3].bew(!bl);
        }
        n3 = 0;
        for (n2 = 0; n2 < 4; ++n2) {
            if (!qac2.ccqt[n2] || qac2.ccqu[n2] <= 0) continue;
            ++n3;
        }
        this.ccvz.bdx(nfb.cdbt.aad(new nls(n3), new nls(4)).fjh());
        n2 = 0;
        for (n = 0; n < 4; ++n) {
            if (!qac2.ccqt[n] || qac2.ccqu[n] <= 0 || n2 >= 4) continue;
            this.ccwa[n2].aag(this.ccuv[n]);
            this.ccwa[n2].bew(false);
            this.ccwb[n2].bdx(this.efj(n));
            this.ccwb[n2].bew(false);
            this.ccwc[n2].bdx(this.efm(qac2.ccqu[n]));
            this.ccwc[n2].bew(false);
            ++n2;
        }
        while (n2 < 4) {
            this.ccwa[n2].bew(true);
            this.ccwb[n2].bew(true);
            this.ccwc[n2].bew(true);
            ++n2;
        }
        this.ccwg.acc(this.ccwi != 0 ? SFColorRGBA.COLORSHIFT_NEUTRAL : this.ccvr);
    }

    @Override
    protected void beu(boolean bl) {
        super.beu(bl);
        this.ccuu.umj().aaa(bl, this.ccwk);
    }
}

