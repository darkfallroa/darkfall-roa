// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qgj
extends kgd {
    public static final int ceoo = 210;
    public static final int ceop = 40;
    private static final int ceoq = 32;
    private final SFGuiDarkfall ceor;
    private kvo aynv;
    private nkh asex;
    private final SFComponentText ceos;
    private final SFComponentText ceot;
    private qgk ceou;
    private String ceov = "";
    private String ceiy = "";
    private int ceow = 0;
    private final kwy ceox = new kwz(new kbp("Arial", 11, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ceoy = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);

    public qgj(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint) {
        super(sFGuiDarkfall, "Crafting stat tile", sFPoint, new SFSize(210, 40));
        this.ceor = sFGuiDarkfall;
        int n = 42;
        int n2 = Math.max(0, 210 - n - 4);
        this.ceos = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 2), new SFSize(n2, 20), this.ceox, "");
        this.aal(this.ceos);
        this.ceot = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 20), new SFSize(n2, 16), this.ceoy, "");
        this.aal(this.ceot);
        this.pex();
    }

    public void aaa(String string, String string2, int n, nkh nkh2, qgk qgk2) {
        this.ceov = string == null ? "" : string;
        this.ceiy = string2 == null ? "" : string2;
        this.ceow = n;
        this.ceou = qgk2;
        this.ceos.bdx(this.ceiy);
        this.ceot.bdx("x " + n);
        this.aaf(nkh2);
        this.bew(false);
    }

    public void pex() {
        this.ceov = "";
        this.ceiy = "";
        this.ceow = 0;
        this.ceou = null;
        this.ceos.bdx("");
        this.ceot.bdx("");
        if (this.aynv != null) {
            this.aynv.bew(true);
        }
        this.bew(true);
    }

    @Override
    public void lyq() {
        if (this.ceou != null && this.ceov.length() > 0) {
            this.ceou.cce(this.ceov);
        }
    }

    private void aaf(nkh nkh2) {
        if (nkh2 == null) {
            this.asex = null;
            if (this.aynv != null) {
                this.aynv.bew(true);
            }
            return;
        }
        if (this.aynv == null) {
            this.aynv = new kvo((kbr)this.ceor, "Crafting stat icon", new SFPoint(4, 4), new SFSize(32, 32), nkh2);
            this.aal(this.aynv);
            this.asex = nkh2;
        } else if (nkh2 != this.asex) {
            this.aynv.aag(nkh2);
            this.asex = nkh2;
        }
        this.aynv.bew(false);
    }

    @Override
    public void lzu() {
        if (this.ceiy.length() == 0) {
            return;
        }
        ArrayList<kdu> arrayList = new ArrayList<kdu>();
        arrayList.add(new kdu(this.ceor.axbn, this.ceiy));
        arrayList.add(new kdu(this.ceor.axbq, "Crafted x " + this.ceow));
        this.ceor.aaa(this.asex, arrayList);
    }
}

