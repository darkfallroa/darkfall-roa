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

public class qfx
extends kgd {
    public static final int cemh = 26;
    private final SFComponentText cemi;
    private final SFComponentText cemj;
    private qfy cemk;
    private int ceml = -1;
    private static final int cemm = 130;
    private static final int cemn = 6;
    private final kwy cemo = new kwz(new kbp("Arial", 12, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cemp = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);

    public qfx(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, "Note row", sFPoint, sFSize);
        int n = Math.max(0, sFSize.W - 130);
        this.cemi = new SFComponentText(sFGuiDarkfall, null, new SFPoint(6, 0), new SFSize(Math.max(0, n - 6), 26), this.cemo, "");
        this.aal(this.cemi);
        this.cemj = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 0), new SFSize(130, 26), this.cemp, "");
        this.aal(this.cemj);
    }

    public void aaa(int n, String string, String string2, qfy qfy2) {
        this.ceml = n;
        this.cemk = qfy2;
        this.cemi.bdx(string == null ? "" : string);
        this.cemj.bdx(string2 == null ? "" : string2);
        this.bew(false);
    }

    public void clear() {
        this.ceml = -1;
        this.cemk = null;
        this.cemi.bdx("");
        this.cemj.bdx("");
        this.bew(true);
    }

    @Override
    public void lyq() {
        if (this.cemk != null && this.ceml >= 0) {
            this.cemk.eif(this.ceml);
        }
    }
}

