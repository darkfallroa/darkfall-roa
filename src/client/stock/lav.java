// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lav
extends kay {
    kyp bbcn = new kyp(new kbp("Arial", 12, 800, false), jze.awlm, jze.awkw.newShiftedBy(new SFColorRGBA(0.2f, 0.2f, 0.2f, 1.0f)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
    kyp bbco = new kyp(new kbp("Arial", 10, 800, false), jze.awlm, jze.awkw.newShiftedBy(new SFColorRGBA(0.2f, 0.2f, 0.2f, 1.0f)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
    kyp bbcp = new kyp(new kbp("Arial", 10, 800, false), jze.awly, jze.awkw.newShiftedBy(new SFColorRGBA(0.2f, 0.2f, 0.2f, 1.0f)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
    kyp bbcq = new kyp(new kbp("Arial", 10, 800, false), jze.awlm, jze.awkw.newShiftedBy(new SFColorRGBA(0.2f, 0.2f, 0.2f, 1.0f)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
    kyp bbcr = new kyp(new kbp("Arial", 9, 800, false), jze.awkw, jze.awkw.newShiftedBy(new SFColorRGBA(0.2f, 0.2f, 0.2f, 1.0f)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
    private ndk bbcs = new law(this);
    private ndk bbct = new lax(this);
    private jqs bbcu;
    private SFGuiDarkfall amkp;
    private kyo bbcv;
    private kyo bbcw;
    private kyo bbcx;
    private kyo bbcy;
    kvo bbcz;
    kvo bbda;
    kvo bbdb;
    SFColorRGBA bbdc = new SFColorRGBA(new Color(0, 255, 0));
    SFColorRGBA bbdd = new SFColorRGBA(new Color(0, 255, 0));
    SFColorRGBA bbde = new SFColorRGBA(new Color(0, 255, 0));

    public lav(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, "Village Control Window", new SFPoint(100, 50), new SFSize(340, 340));
        this.amkp = sFGuiDarkfall;
        this.bbcu = sFGuiDarkfall.mfz().aogt;
        nkh nkh2 = new nkh(SFPoint.ZERO, new SFSize(200, 60), "gui/village/village_interface_score_bg.dds");
        kvo kvo2 = new kvo((kbr)this.amkp, null, new SFPoint(0, 162), new SFSize(200, 60), nkh2);
        this.aal(kvo2);
        kvo2.abw(new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.5f));
        int n = 36;
        this.bbcz = new kvo((kbr)this.amkp, null, new SFPoint(kvo2.ovt() / 2 - n / 2, 8), new SFSize(n, n), new nkh(SFPoint.ZERO, new SFSize(36, 36), "gui/village/circle_center.dds", true, true));
        this.aal(this.bbcz);
        this.bbda = new kvo((kbr)this.amkp, null, new SFPoint(18, 120), new SFSize(36, 36), new nkh(SFPoint.ZERO, new SFSize(n, n), "gui/village/circle_center.dds", true, true));
        this.aal(this.bbda);
        this.bbdb = new kvo((kbr)this.amkp, null, new SFPoint(150, 120), new SFSize(36, 36), new nkh(SFPoint.ZERO, new SFSize(n, n), "gui/village/circle_center.dds", true, true));
        this.aal(this.bbdb);
        kvo kvo3 = new kvo((kbr)this.amkp, null, SFPoint.ZERO, new SFSize(200, 200), new nkh(SFPoint.ZERO, new SFSize(340, 340), "gui/village/village_interface_main.dds", true, true));
        this.aal(kvo3);
        int n2 = 0;
        SFSize sFSize = new SFSize(200, 20);
        this.bbcv = new kyo(this.amkp, null, new SFPoint(0, 90), sFSize, this.bbcn, "");
        this.aal(this.bbcv);
        this.bbcw = new kyo(this.amkp, null, new SFPoint(n2, 180), sFSize, this.bbco, "");
        this.aal(this.bbcw);
        this.bbcx = new kyo(this.amkp, null, new SFPoint(n2, 200), sFSize, this.bbcp, "");
        this.aal(this.bbcx);
        this.bbcy = new kyo(this.amkp, null, new SFPoint(0, 160), sFSize, this.bbcr, "Winning Score: 1200");
        this.aal(this.bbcy);
        this.bal(true);
        this.eeq();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    public void eeq() {
        this.bbcv.bdy(this.bbcu.gzm());
        this.bbcw.bdy("Party Score: " + this.bbcu.getScore());
        this.bbcx.bdy("Opponent Score: " + this.bbcu.opd());
        SFColorRGBA sFColorRGBA = new SFColorRGBA(new Color(0, 255, 0));
        SFColorRGBA sFColorRGBA2 = new SFColorRGBA(new Color(255, 0, 0));
        SFColorRGBA sFColorRGBA3 = new SFColorRGBA(new Color(255, 255, 255));
        this.bbcz.abw(sFColorRGBA3);
        this.bbdc = sFColorRGBA3;
        this.bbdb.abw(sFColorRGBA3);
        this.bbdd = sFColorRGBA3;
        this.bbda.abw(sFColorRGBA3);
        this.bbde = sFColorRGBA3;
        if (this.bbcu.ddb(czj.swg)) {
            this.bbcz.abw(sFColorRGBA);
            this.bbdc = sFColorRGBA;
        } else if (this.bbcu.ddc(czj.swg)) {
            this.bbcz.abw(sFColorRGBA2);
            this.bbdc = sFColorRGBA2;
        }
        if (this.bbcu.ddb(czj.swh)) {
            this.bbdb.abw(sFColorRGBA);
            this.bbdd = sFColorRGBA;
        } else if (this.bbcu.ddc(czj.swh)) {
            this.bbdb.abw(sFColorRGBA2);
            this.bbdd = sFColorRGBA2;
        }
        if (this.bbcu.ddb(czj.swi)) {
            this.bbda.abw(sFColorRGBA);
            this.bbde = sFColorRGBA;
        } else if (this.bbcu.ddc(czj.swi)) {
            this.bbda.abw(sFColorRGBA2);
            this.bbde = sFColorRGBA2;
        }
    }

    void tick() {
        if (this.bbcu.ddd(czj.swg)) {
            this.aaa(this.bbcz, this.bbdc);
        }
        if (this.bbcu.ddd(czj.swh)) {
            this.aaa(this.bbdb, this.bbdd);
        }
        if (this.bbcu.ddd(czj.swi)) {
            this.aaa(this.bbda, this.bbde);
        }
    }

    private void aaa(kvo kvo2, SFColorRGBA sFColorRGBA) {
        if (kvo2 == null) {
            return;
        }
        double d = this.amkp.axkj.ryj();
        double d2 = Math.abs(Math.sin(d * 5.0));
        SFColorRGBA sFColorRGBA2 = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, 0.25f);
        SFColorRGBA sFColorRGBA3 = SFColorRGBA.newLerp(sFColorRGBA, sFColorRGBA2, (float)d2);
        kvo2.abw(sFColorRGBA3);
    }

    private void bal(boolean bl) {
        this.amkp.axkj.rym().aaa(bl, this.bbcs);
        this.amkp.mfz().aogt.opc().aaa(bl, this.bbct);
    }
}

