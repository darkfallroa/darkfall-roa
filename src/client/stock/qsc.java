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

public class qsc
extends kgd {
    public static final int chjm = 24;
    private static final int chjn = 10;
    private static final int chjo = 80;
    private static final int chjp = 8;
    private final SFGuiDarkfall chjq;
    private final SFComponentText chjr;
    private final SFComponentText chjs;
    final qsf chjt;
    private String ceiy = null;
    private final kwy chju = new kwz(new kbp("Arial", 11, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy chjv = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);

    public qsc(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, qsf qsf2) {
        super(sFGuiDarkfall, "Nearby player row", sFPoint, sFSize);
        this.chjq = sFGuiDarkfall;
        this.chjt = qsf2;
        int n = Math.max(0, sFSize.W - 10 - 80 - 8);
        this.chjr = new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, 0), new SFSize(n, 24), this.chju, "");
        this.aal(this.chjr);
        int n2 = 10 + n + 8;
        this.chjs = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n2, 0), new SFSize(80, 24), this.chjv, "");
        this.aal(this.chjs);
        this.pex();
    }

    public void ace(String string, int n) {
        this.ceiy = string == null ? "" : string;
        this.chjr.bdx(this.ceiy);
        this.chjs.bdx(n + "m");
        this.bew(false);
    }

    public void pex() {
        this.ceiy = null;
        this.chjr.bdx("");
        this.chjs.bdx("");
        this.bew(true);
    }

    @Override
    public void lzj() {
        super.lzj();
        if (this.chjt == null) {
            return;
        }
        if (this.ceiy == null || this.ceiy.length() == 0) {
            return;
        }
        String string = this.ceiy;
        String[] stringArray = new String[]{"Teleport to", "Recall to me"};
        ndk[] ndkArray = new ndk[]{new qsd(this, string), new qse(this, string)};
        this.chjq.aaa(stringArray, ndkArray);
    }
}

