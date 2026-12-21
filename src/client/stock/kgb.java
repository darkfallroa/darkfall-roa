// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kgb
extends kay {
    final kwy ayab = new kwz(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private static final kwy ayac = new kwz(new kbp("Arial", 9, 800, false), sjj.cwcf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private kxb ayad;
    private SFComponentText ayae;

    public kgb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, 30);
    }

    public kgb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, int n) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        jeo jeo2 = new jeo(sFGuiDarkfall, null, SFPoint.ZERO, sFSize, null);
        this.aal(jeo2);
        this.ayae = new SFComponentText(sFGuiDarkfall, null, new SFPoint(8, 0), new SFSize(sFSize.W - 18, sFSize.H), ayac, "");
        this.ayae.bew(true);
        jeo2.aal(this.ayae);
        this.ayad = new kxb(this.axfv, null, new SFPoint(5, 8), new SFSize(sFSize.W - 15, sFSize.H - 16), sFGuiDarkfall.awze, n, sFSize.W - 15);
        jeo2.aal(this.ayad);
        this.ayad.barz.mvk().aaa(true, new kgc(this));
    }

    public void aaj(nlg nlg2) {
        if (this.ayae == null) {
            return;
        }
        if (nlg2 == null) {
            this.ayae.bdx("");
            this.ayae.bew(true);
            return;
        }
        this.ayae.bdx(nlg2.fjh());
        this.pem();
    }

    void pem() {
        if (this.ayae == null) {
            return;
        }
        String string = this.ayad.barz.mvl();
        boolean bl = string != null && !string.isEmpty();
        boolean bl2 = this.ayae.pqo() != null && !this.ayae.pqo().isEmpty();
        this.ayae.bew(bl || !bl2);
    }

    public ndi pen() {
        return this.ayad.barz.mvk();
    }

    public String getText() {
        return this.ayad.barz.mvl();
    }

    public void setText(String string) {
        this.ayad.barz.bao(string);
    }
}

