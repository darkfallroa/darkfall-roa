// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qqe
extends kuh {
    private static final int chbi = 4;
    private static final int chbj = 16;
    public static final SFSize chbk = new SFSize(138, 40);
    private final SFComponentText chbl;
    private final SFComponentText chbm;

    public qqe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.anql);
        this.chbl = new SFComponentText(sFGuiDarkfall, null, new SFPoint(4, 4), new SFSize(sFSize.W - 8, 16), sFGuiDarkfall.awuf, "");
        this.aal(this.chbl);
        this.chbm = new SFComponentText(sFGuiDarkfall, null, new SFPoint(4, 20), new SFSize(sFSize.W - 8, 16), sFGuiDarkfall.awuf, "");
        this.aal(this.chbm);
    }

    public void aas(String string, int n, int n2) {
        this.chbl.bdx(string == null ? "" : string);
        Object object = n == 1 ? "1 member" : n + " members";
        this.chbm.bdx((String)(n2 < 0 ? object : (String)object + "  -  " + n2 + "m"));
    }

    @Override
    public void lzw() {
        super.lzw();
        int n = Math.max(0, this.ovt() - 8);
        this.chbl.aaj(4, 4, n, 16);
        this.chbm.aaj(4, 20, n, 16);
    }

    @Override
    public SFCursor mpq() {
        return this.axfv.axla;
    }

    @Override
    public void lyq() {
        ((hus)this.ovj()).mpg();
    }
}

