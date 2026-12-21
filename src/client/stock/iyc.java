// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.Date;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iyc
extends kay {
    private static final Color ciuv = new Color(58, 42, 26);
    private static final Color ciuw = new Color(92, 70, 45);
    private static final Color ciux = new Color(46, 110, 46);
    private static final int ciuy = 24;
    private static final int ciuz = 300;
    private final kwy civa = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(ciuv), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy civb = new kwz(new kbp("Ariel", 8, 500, false), new SFColorRGBA(ciuw), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
    private final kwy civc = new kwz(new kbp("Ariel", 8, 700, false), new SFColorRGBA(ciuv), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy civd = new kwz(new kbp("Ariel", 8, 700, false), new SFColorRGBA(ciuw), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy cive = new kwz(new kbp("Ariel", 8, 700, false), new SFColorRGBA(ciux), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, false);
    private kvo civf;
    private kvo asrl;
    private SFComponentText asrm;
    private SFComponentText asrq;
    private SFComponentText civg;
    private SFComponentText civh;
    private SFComponentText civi;
    private kvo civj;
    private int ogj = -1;

    public iyc(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        nkh nkh2 = new nkh(0, 0, sFSize.W, sFSize.H - 6, "gui/journal/taskbook_row_sel.dds", false, false);
        this.civf = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(sFSize.W, sFSize.H - 6), nkh2);
        this.civf.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.35f));
        this.civf.bew(true);
        this.aal(this.civf);
        nkh nkh3 = new nkh(16, 60, "gui/background/selected_task_icon.dds", true, true);
        this.asrl = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(4, 12), new SFSize(14, 36), nkh3);
        this.asrl.bew(true);
        this.aal(this.asrl);
        this.asrm = new SFComponentText(sFGuiDarkfall, null, new SFPoint(24, 6), new SFSize(268, 16), this.civa, "");
        this.aal(this.asrm);
        this.asrq = new SFComponentText(sFGuiDarkfall, null, new SFPoint(24, 22), new SFSize(268, 28), this.civb, "");
        this.aal(this.asrq);
        this.civg = new SFComponentText(sFGuiDarkfall, null, new SFPoint(300, 6), new SFSize(64, 14), this.civc, "");
        this.aal(this.civg);
        this.civh = new SFComponentText(sFGuiDarkfall, null, new SFPoint(364, 6), new SFSize(sFSize.W - 300 - 64, 14), this.civd, "");
        this.aal(this.civh);
        this.civi = new SFComponentText(sFGuiDarkfall, null, new SFPoint(300, 20), new SFSize(sFSize.W - 300, 14), this.civd, "");
        this.aal(this.civi);
        nkh nkh4 = new nkh(0, 0, sFSize.W - 24, 12, "gui/journal/taskbook_divider2.dds", false, false);
        this.civj = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(12, sFSize.H - 13), new SFSize(sFSize.W - 24, 12), nkh4);
        this.civj.bew(true);
        this.aal(this.civj);
    }

    void aaa(cce cce2, boolean bl, int n) {
        boolean bl2;
        this.ogj = cce2.ID;
        this.asrl.bew(!bl);
        this.civf.bew(!bl);
        this.civj.bew(false);
        this.asrm.bdx(new nmc(cce2.Name).fjh().toUpperCase());
        this.asrq.bdx(new nmc(cce2.Description).fjh());
        boolean bl3 = bl2 = cce2.AvailabilityTimeWindow > 0L;
        if (bl2) {
            if (cce2.fft) {
                this.civg.aab(this.cive);
                this.civg.bdx(nfb.brkl.fjh());
                this.civh.bdx("");
            } else {
                this.civg.aab(this.civc);
                this.civg.bdx(nfb.ciwy.fjh());
                if (n != -1) {
                    this.civh.aab(qha.efo(n));
                    this.civh.bdx(qha.eis(n));
                } else {
                    this.civh.aab(this.civd);
                    this.civh.bdx(nfb.brkn.fjh());
                }
            }
            long l = eak.aab(cce2.ofo, cce2.AvailabilityTimeWindow);
            long l2 = cce2.AvailabilityTimeWindow - (new Date().getTime() - l);
            long l3 = l2 / 1000L / 60L;
            long l4 = l3 / 60L;
            long l5 = l4 / 24L;
            nls nls2 = new nls((int)(l4 % 24L));
            nls nls3 = new nls((int)(l3 % 60L));
            nls nls4 = new nls((int)l5);
            nlg nlg2 = l5 > 0L ? nfb.brkp.aad(nls4, nls2, nls3) : nfb.brko.aad(nls2, nls3);
            this.civi.bdx((cce2.fft ? nfb.brkq.aad(nlg2) : nfb.brkr.aad(nlg2)).fjh());
        } else if (cce2.fft) {
            this.civg.aab(this.cive);
            this.civg.bdx(nfb.brkl.fjh());
            this.civh.bdx("");
            this.civi.bdx("");
        } else {
            this.civg.aab(this.civc);
            this.civg.bdx(nfb.brkm.aad(new nls(cce2.CurrentStage + 1), new nls(cce2.ofk)).fjh());
            this.civh.bdx("");
            int n2 = 0;
            int n3 = 0;
            for (int i = 0; i < cce2.ofq.length; ++i) {
                n2 += cce2.ofr[i];
                n3 += cce2.ofq[i];
            }
            this.civi.bdx((String)(n3 > 0 ? n2 + " / " + n3 : ""));
        }
    }

    void npk() {
        this.ogj = -1;
        this.asrl.bew(true);
        this.civf.bew(true);
        this.civj.bew(true);
        this.asrm.bdx("");
        this.asrq.bdx("");
        this.civg.bdx("");
        this.civh.bdx("");
        this.civi.bdx("");
    }

    int fla() {
        return this.ogj;
    }

    @Override
    public void aaa(boolean bl, kau kau2) {
    }
}

