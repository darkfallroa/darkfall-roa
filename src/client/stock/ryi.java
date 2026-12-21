// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ryi
extends kay {
    private static final int ctfb = 12;
    private static final int ctfc = 28;
    private static final int ctfd = 22;
    private static final int ctfe = 140;
    private static final int ctff = 150;
    private static final int ctfg = 96;
    private static final int ctfh = 422;
    private static final int ctfi = 260;
    private static final int ctfj = 0;
    private static final int ctfk = 1;
    private static final int ctfl = 2;
    private static final int ctfm = 3;
    private static final int ctfn = 4;
    private static final int ctfo = 5;
    private static final int ctfp = 6;
    private static final int ctfq = 7;
    private static final int ctfr = 8;
    private static final int ctfs = 9;
    private static final int[] ctft = new int[]{0, 1, -10, 1, 0, 0, 0, 0, 0};
    private static final int[] ctfu = new int[]{40, 10, 30, 3, 5, 255, 255, 255, 255};
    private static final nlg[] ctfv = new nlg[]{nfb.cxjv, nfb.cxjw, nfb.cxjx, nfb.cxjy, nfb.cxjz, nfb.cxkg, nfb.cxkh, nfb.cxki, nfb.cxkj};
    private static final int ctfw = 0;
    private static final int ctfx = 1;
    private static final int ctfy = 2;
    private static final int ctfz = 3;
    private static final int ctga = 4;
    private static final nlg[] ctgb = new nlg[]{nfb.cxkk, nfb.cxkl, nfb.cxkm, nfb.cxkn};
    private static final nlg[] ctgc = new nlg[]{nfb.cxjt, nfb.cxju};
    private static final nlg[] ctgd = new nlg[]{nfb.cxka, nfb.cxkb, nfb.cxkc, nfb.cxkd, nfb.cxke, nfb.cxkf};
    public static final SFSize ctge = new SFSize(694, 304);
    final SFGuiDarkfall ctgf;
    private final lez[] ctgg = new lez[2];
    private final ldp[] ctgh = new ldp[9];
    private final SFComponentText[] ctgi = new SFComponentText[9];
    final lez[] ctgj = new lez[4];
    final let ctgk;
    final SFComponentText ctgl;
    boolean ctgm;
    int ctgn;
    private final ndk ctgo = new ryj(this);
    private final ndk ctgp = new ryk(this);
    private final ndk ctgq = new ryl(this);
    private final ndk ctgr = new rym(this);
    private final ndk ctgs = new ryn(this);

    public ryi(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint) {
        super(sFGuiDarkfall, string, sFPoint, ctge);
        Object object;
        Object object2;
        int n;
        int n2;
        this.ctgf = sFGuiDarkfall;
        this.aal(new kuh(sFGuiDarkfall, null, SFPoint.ZERO, ctge, sFGuiDarkfall.axat.azng));
        int n3 = 12;
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(12, n3), new SFSize(140, 22), sFGuiDarkfall.awvu, nfb.cxjs.fjh()));
        int n4 = 152;
        for (n2 = 0; n2 < 2; ++n2) {
            n = n2;
            object2 = ctgc[n2].fjh();
            object = lez.aaa(sFGuiDarkfall, sFGuiDarkfall.awys, (String)object2);
            this.ctgg[n2] = new lez((kbr)sFGuiDarkfall, null, new SFPoint(n4, n3 + (22 - ((SFSize)object).H) / 2), (SFSize)object, sFGuiDarkfall.awys, (String)object2);
            this.aal(this.ctgg[n2]);
            this.ctgg[n2].pti().aaa(true, new ryo(this, n));
            n4 += ((SFSize)object).W + 16;
        }
        n3 += 28;
        for (n2 = 0; n2 < 9; ++n2) {
            this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(12, n3), new SFSize(140, 22), sFGuiDarkfall.awvu, ctfv[n2].fjh()));
            this.ctgh[n2] = new ldp(sFGuiDarkfall, null, new SFPoint(152, n3), new SFSize(150, 22), sFGuiDarkfall.axca, ctft[n2], ctfu[n2], false, ctft[n2], 1.0, this.ctgo);
            this.aal(this.ctgh[n2]);
            this.ctgi[n2] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(310, n3), new SFSize(96, 22), sFGuiDarkfall.awvu, "");
            this.aal(this.ctgi[n2]);
            n3 += 28;
        }
        n3 = 12;
        for (n2 = 0; n2 < 4; ++n2) {
            n = n2;
            object2 = ctgb[n2].fjh();
            object = lez.aaa(sFGuiDarkfall, sFGuiDarkfall.awys, (String)object2);
            this.ctgj[n2] = new lez((kbr)sFGuiDarkfall, null, new SFPoint(422, n3 + (22 - ((SFSize)object).H) / 2), (SFSize)object, sFGuiDarkfall.awys, (String)object2);
            this.aal(this.ctgj[n2]);
            this.ctgj[n2].pti().aaa(true, new ryp(this, n));
            n3 += 28;
        }
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(422, n3 += 8), new SFSize(260, 22), sFGuiDarkfall.awvu, nfb.cxko.fjh()));
        this.ctgk = new let(sFGuiDarkfall, null, new SFPoint(422, n3 += 26), new SFSize(260, 22), sFGuiDarkfall.axag, 64);
        this.aal(this.ctgk);
        n2 = 126;
        lfp lfp2 = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(422, n3 += 32), new SFSize(n2, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxkp.fjh());
        this.aal(lfp2);
        lfp2.pti().aaa(true, this.ctgq);
        object2 = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(422 + n2 + 8, n3), new SFSize(n2, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxkq.fjh());
        this.aal((SFComponent)object2);
        ((SFControlButton)object2).pti().aaa(true, this.ctgr);
        this.ctgl = new SFComponentText(sFGuiDarkfall, null, new SFPoint(422, n3 += 32), new SFSize(260, 44), sFGuiDarkfall.awwf, "");
        this.aal(this.ctgl);
        object = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(ryi.ctge.W - 12 - 160, ryi.ctge.H - 12 - 24), new SFSize(160, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxkv.fjh());
        this.aal((SFComponent)object);
        ((SFControlButton)object).pti().aaa(true, this.ctgs);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ctgf.crih.crcd.aaa(true, this.ctgp);
        this.yby();
    }

    @Override
    public void cne() {
        this.ctgf.crih.crcd.aaa(false, this.ctgp);
        super.cne();
    }

    private int fnx(int n) {
        return (int)Math.round(this.ctgh[n].puv());
    }

    void ybx() {
        rte rte2 = this.ctgf.crih.xsc();
        rte2.crbk = this.ctgn;
        rte2.Size = this.fnx(0);
        rte2.chah = this.fnx(1);
        rte2.crbl = this.fnx(2);
        rte2.crbp = this.fnx(3);
        rte2.crbq = this.fnx(4);
        rte2.crbr = this.fnx(5);
        rte2.crbs = this.fnx(6);
        rte2.crbt = this.fnx(7);
        rte2.crbu = this.fnx(8);
        rte2.crbm = this.ctgj[0].ptk();
        rte2.crbn = this.ctgj[1].ptk();
        rte2.crbo = this.ctgj[2].ptk();
        rte2.crbv = this.ctgj[3].ptk();
        this.aad(rte2);
        this.aae(rte2);
        this.ctgf.crih.aab(rte2);
    }

    void yby() {
        rte rte2 = this.ctgf.crih.xsc();
        this.ctgm = true;
        try {
            this.ctgn = rte2.crbk;
            this.ctgh[0].aht(rte2.Size);
            this.ctgh[1].aht(rte2.chah);
            this.ctgh[2].aht(rte2.crbl);
            this.ctgh[3].aht(rte2.crbp);
            this.ctgh[4].aht(rte2.crbq);
            this.ctgh[5].aht(rte2.crbr);
            this.ctgh[6].aht(rte2.crbs);
            this.ctgh[7].aht(rte2.crbt);
            this.ctgh[8].aht(rte2.crbu);
            this.ctgj[0].bgn(rte2.crbm);
            this.ctgj[1].bgn(rte2.crbn);
            this.ctgj[2].bgn(rte2.crbo);
            this.ctgj[3].bgn(rte2.crbv);
        }
        finally {
            this.ctgm = false;
        }
        this.aad(rte2);
        this.aae(rte2);
        this.aaf(rte2);
    }

    private void aad(rte rte2) {
        for (int i = 0; i < this.ctgg.length; ++i) {
            this.ctgg[i].bgn(rte2.crbk == i);
        }
    }

    private void aae(rte rte2) {
        this.ctgi[0].bdx(Integer.toString(rte2.Size));
        this.ctgi[1].bdx(Integer.toString(rte2.chah));
        this.ctgi[2].bdx(Integer.toString(rte2.crbl));
        this.ctgi[3].bdx(Integer.toString(rte2.crbp));
        this.ctgi[4].bdx(ctgd[rte2.crbq].fjh());
        this.ctgi[5].bdx(Integer.toString(rte2.crbr));
        this.ctgi[6].bdx(Integer.toString(rte2.crbs));
        this.ctgi[7].bdx(Integer.toString(rte2.crbt));
        this.ctgi[8].bdx(Integer.toString(rte2.crbu));
    }

    private void aaf(rte rte2) {
        int n;
        boolean bl = !rte2.xry();
        boolean bl2 = rte2.crbq == 5;
        for (n = 0; n < 9; ++n) {
            this.ctgh[n].bga(!(switch (n) {
                case 3 -> bl && rte2.crbo;
                case 5, 6, 7 -> bl && bl2;
                case 8 -> bl && rte2.crbv;
                default -> bl;
            }));
        }
        for (n = 0; n < 4; ++n) {
            this.ctgj[n].bga(!bl);
        }
    }
}

