// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qwh
extends kay {
    private final kyp cjkk = new kyp(new kbp("Arial", 11, 800, false), jze.awlm, jze.awkw.newShiftedBy(new SFColorRGBA(0.2f, 0.2f, 0.2f, 1.0f)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
    private final kyp cjkl = new kyp(new kbp("Arial", 10, 800, false), jze.awkw, jze.awkw.newShiftedBy(new SFColorRGBA(0.2f, 0.2f, 0.2f, 1.0f)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
    private final ndk cjkm = new qwi(this);
    private SFGuiDarkfall amkp;
    private qwe cjkn;
    private kyo cjko;
    private kyo cjkp;
    private kyo cjkq;
    private static final int cjkr = 280;
    private static final int cjks = 170;
    private static final int cjkt = 140;

    public qwh(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, "Beneath the Roots HUD", new SFPoint(0, 0), new SFSize(280, 170));
        this.amkp = sFGuiDarkfall;
        this.cjkn = sFGuiDarkfall.mfz().cjjs;
        kvo kvo2 = new kvo((kbr)this.amkp, null, new SFPoint(0, 0), new SFSize(280, 140), new nkh(SFPoint.ZERO, new SFSize(280, 140), "gui/village/village_interface_score_bg.dds"));
        kvo2.abw(new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.6f));
        this.aal(kvo2);
        SFSize sFSize = new SFSize(280, 26);
        kyo kyo2 = new kyo(this.amkp, null, new SFPoint(0, 8), sFSize, this.cjkk, "Beneath the Roots");
        this.aal(kyo2);
        this.cjko = new kyo(this.amkp, null, new SFPoint(0, 42), sFSize, this.cjkl, "");
        this.aal(this.cjko);
        this.cjkp = new kyo(this.amkp, null, new SFPoint(0, 76), sFSize, this.cjkl, "");
        this.aal(this.cjkp);
        this.cjkq = new kyo(this.amkp, null, new SFPoint(0, 110), sFSize, this.cjkl, "");
        this.aal(this.cjkq);
        this.bal(true);
        this.eeq();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    public void eeq() {
        if (this.cjkn == null) {
            return;
        }
        this.cjko.bdy(this.cjkn.vtf());
        this.cjkp.bdy(this.cjkn.vtg());
        this.cjkq.bdy(this.cjkn.vth());
    }

    private void bal(boolean bl) {
        this.amkp.mfz().cjjs.vtd().aaa(bl, this.cjkm);
    }
}

