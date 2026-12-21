// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ixx
extends kay {
    private static final Color ccya = new Color(58, 42, 26);
    private static final Color ccyd = new Color(92, 70, 45);
    private static final int ccye = 252;
    private final ndk asqo = new ixy(this);
    private final ndk cuus = new ixz(this);
    private final SFComponentText asqp;
    private final SFComponentText asqq;
    private final SFComponentText asqr;
    private final kvo ccyg;
    private final SFComponentText asqs;
    private final SFComponentText asqt;
    private final SFComponentText asqu;
    private final SFComponentText asqv;
    private final SFComponentText asqw;
    private final SFComponentText ccyh;
    private final kvo ccyi;
    private final kvo cdlu;
    private final kvo cevc;
    private final nkh cevd;
    private final nkh cevi;
    private final iyg asqy;
    private final iyi asqz;
    private final iye asra;
    private int ogj = -1;
    private boolean cevj = false;
    SFGuiDarkfall amkp;
    private SFSize erd;
    private final kwy cevk = new kwz(new kbp("Arial", 10, 800, false), new SFColorRGBA(ccya), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
    private final kwy cevl = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(ccyd), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy cevm = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(ccyd), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
    private final kwy cevn = new kwz(new kbp("Arial", 10, 800, false), new SFColorRGBA(ccya), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy cevo = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(ccyd), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
    private final kwy cevp = new kwz(new kbp("Arial", 10, 800, false), new SFColorRGBA(ccya), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy cevq = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(ccya), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy cevr = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(ccya), SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);

    public ixx(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.erd = sFSize;
        this.amkp = sFGuiDarkfall;
        this.asqp = new SFComponentText(this.amkp, null, new SFPoint(120, 46), new SFSize(264, 44), this.cevk, "");
        this.aal(this.asqp);
        nkh nkh2 = new nkh(0, 0, 79, 23, "gui/journal/taskbook_decor_left.dds", false, false);
        nkh nkh3 = new nkh(0, 0, 79, 23, "gui/journal/taskbook_decor_right.dds", false, false);
        this.aal(new kvo((kbr)this.amkp, null, new SFPoint(36, 50), new SFSize(79, 23), nkh2));
        this.aal(new kvo((kbr)this.amkp, null, new SFPoint(389, 50), new SFSize(79, 23), nkh3));
        this.asqq = new SFComponentText(this.amkp, null, new SFPoint(120, 92), new SFSize(264, 16), this.cevl, "");
        this.aal(this.asqq);
        this.asqr = new SFComponentText(this.amkp, null, new SFPoint(61, 110), new SFSize(382, 50), this.cevm, "");
        this.aal(this.asqr);
        nkh nkh4 = new nkh(0, 0, 322, 101, "gui/journal/taskbook_target_long.dds", false, false);
        this.ccyg = new kvo((kbr)this.amkp, null, new SFPoint(91, 164), new SFSize(322, 101), nkh4);
        this.aal(this.ccyg);
        this.asqt = new SFComponentText(this.amkp, null, new SFPoint(91, 189), new SFSize(322, 18), this.cevn, "");
        this.aal(this.asqt);
        this.asqs = new SFComponentText(this.amkp, null, new SFPoint(91, 211), new SFSize(322, 40), this.cevo, "");
        this.aal(this.asqs);
        this.cevd = new nkh(0, 0, 22, 24, "gui/journal/taskbook_check_on.dds", false, false);
        this.cevi = new nkh(0, 0, 22, 24, "gui/journal/taskbook_check_off.dds", false, false);
        this.ccyh = new SFComponentText(this.amkp, null, new SFPoint(62, 282), new SFSize(210, 24), this.cevr, nfb.ciwx.fjh());
        this.aal(this.ccyh);
        this.ccyi = new kvo((kbr)this.amkp, null, new SFPoint(282, 282), new SFSize(22, 24), this.cevi);
        this.aal(this.ccyi);
        sds sds2 = new sds(this);
        this.ccyi.ova().aaa(true, sds2);
        this.ccyh.ova().aaa(true, sds2);
        nkh nkh5 = new nkh(0, 0, 462, 30, "gui/journal/taskbook_divider1.dds", false, false);
        this.cdlu = new kvo((kbr)this.amkp, null, new SFPoint(21, 320), new SFSize(462, 30), nkh5);
        this.aal(this.cdlu);
        this.asqu = new SFComponentText(this.amkp, null, new SFPoint(120, 354), new SFSize(264, 20), this.cevp, "");
        this.aal(this.asqu);
        this.asqy = new iyg(this.amkp, null, new SFPoint(67, 382), new SFSize(370, 310));
        this.aal(this.asqy);
        this.cevc = new kvo((kbr)this.amkp, null, new SFPoint(21, 530), new SFSize(462, 30), nkh5);
        this.aal(this.cevc);
        this.asqv = new SFComponentText(this.amkp, null, new SFPoint(120, 562), new SFSize(264, 18), this.cevq, "");
        this.aal(this.asqv);
        this.asqw = new SFComponentText(this.amkp, null, new SFPoint(120, 562), new SFSize(264, 18), this.cevq, "");
        this.aal(this.asqw);
        this.asqz = new iyi(this.amkp, null, new SFPoint(67, 586), new SFSize(370, 130));
        this.aal(this.asqz);
        this.asra = new iye(this.amkp, null, new SFPoint(67, 586), new SFSize(370, 130));
        this.aal(this.asra);
    }

    @Override
    public void cnd() {
        this.bdd(true);
        super.cnd();
    }

    @Override
    public void cne() {
        this.bdd(false);
        super.cne();
    }

    public void dag(int n) {
        Object object;
        Object object2;
        this.ogj = n;
        Map map2 = this.amkp.mfz().aogo.ons();
        cce cce2 = (cce)map2.get(n);
        if (cce2 == null) {
            return;
        }
        boolean bl = cce2.fft;
        int n2 = cce2.CurrentStage;
        this.asqp.bdx(new nmc(cce2.Name).fjh().toUpperCase());
        String string = bl ? nfb.brkl.fjh() : (cce2.ofk > 1 ? nfb.brkg.aad(new nls(n2 + 1)).fjh() : "");
        this.asqq.bdx(string);
        this.asqr.ahl(61, string.isEmpty() ? 92 : 110);
        this.asqr.bdx(new nmc(cce2.ofl).fjh());
        if (bl) {
            this.ccyg.bew(true);
            this.asqt.bdx("");
            this.asqs.bdx("");
        } else {
            this.ccyg.bew(false);
            this.asqt.bdx(nfb.brkh.fjh().toUpperCase());
            object2 = new StringBuilder();
            Map map3 = cce2.bdm();
            int n3 = 0;
            for (Map.Entry entry : map3.entrySet()) {
                object = hry.cxk((Integer)entry.getKey());
                String string2 = ((SFGuiItemClass)object).miq().fjh();
                int n4 = (Integer)entry.getValue();
                if (n3 < cce2.ofq.length) {
                    if (((StringBuilder)object2).length() > 0) {
                        ((StringBuilder)object2).append('\n');
                    }
                    ((StringBuilder)object2).append(cce2.ofq[n3] - n4).append(' ').append(string2);
                }
                ++n3;
            }
            this.asqs.bdx(((StringBuilder)object2).toString());
        }
        this.asqu.bdx(nfb.brki.fjh().toUpperCase());
        object2 = cce2.fki();
        this.asqy.aav((Map)object2);
        int n5 = Math.min(Math.max(530, 382 + object2.size() * 26 + 14), 614);
        this.cevc.ahl(21, n5);
        this.asqv.ahl(120, n5 + 28);
        this.asqw.ahl(120, n5 + 28);
        this.asqz.ahl(67, n5 + 50);
        this.asra.ahl(67, n5 + 50);
        List list = cce2.fkj();
        boolean bl2 = list.size() > 0;
        this.asqv.bdx(bl2 ? nfb.brkj.fjh().toUpperCase() : "");
        this.asqz.adr(list);
        this.asqz.bew(!bl2);
        boolean bl3 = cce2.Repeatable;
        if (bl3) {
            object = cce2.fkk();
            this.asqw.bdx(nfb.cixa.fjh().toUpperCase());
            this.asra.bew(false);
            this.asra.aaa((eaj[])object);
        } else {
            this.asqw.bdx("");
            this.asra.bew(true);
        }
        this.cevc.bew(!bl2 && !bl3);
        object = this.amkp.mfz().aogo;
        this.bua(((jqd)object).ont().contains(cce2));
        this.ccyi.bew(bl);
        this.ccyh.bew(bl);
    }

    private void bua(boolean bl) {
        this.cevj = bl;
        this.ccyi.aag(bl ? this.cevd : this.cevi);
    }

    void yje() {
        cce cce2;
        jqd jqd2 = this.amkp.mfz().aogo;
        cce cce3 = cce2 = this.ogj < 0 ? null : (cce)jqd2.ons().get(this.ogj);
        if (cce2 == null) {
            return;
        }
        boolean bl = jqd2.ont().contains(cce2);
        if (bl != this.cevj) {
            this.bua(bl);
        }
    }

    void npi() {
        jqd jqd2 = this.amkp.mfz().aogo;
        if (!this.cevj) {
            boolean bl = jqd2.dcx(this.ogj);
            this.bua(bl);
        } else {
            jqd2.dcy(this.ogj);
            this.bua(false);
        }
    }

    void npj() {
        this.dag(this.ogj);
    }

    private void bdd(boolean bl) {
        this.amkp.mfz().aogo.onx().aaa(bl, this.asqo);
        this.amkp.mfz().aogo.ony().aaa(bl, this.cuus);
    }
}

