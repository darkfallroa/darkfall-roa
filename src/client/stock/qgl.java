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

public class qgl
extends kgd {
    public static final int ceoz = 28;
    public static final int cepa = 24;
    private final SFGuiDarkfall cepb;
    private final SFComponentText[] cepc;
    private final boolean cepd;
    private kvo aynv;
    private nkh asex;
    private final kwy cepe = new kwz(new kbp("Arial", 13, 700, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cepf = new kwz(new kbp("Arial", 12, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);

    public qgl(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, int[] nArray, int[] nArray2, boolean bl, boolean bl2) {
        super(sFGuiDarkfall, "Journal grid row", sFPoint, sFSize);
        this.cepb = sFGuiDarkfall;
        this.cepd = bl2;
        kwy kwy2 = bl ? this.cepe : this.cepf;
        this.cepc = new SFComponentText[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            this.cepc[i] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(nArray[i], 0), new SFSize(nArray2[i], 28), kwy2, "");
            this.aal(this.cepc[i]);
        }
    }

    public void acf(String[] stringArray) {
        for (int i = 0; i < this.cepc.length; ++i) {
            this.cepc[i].bdx(stringArray != null && i < stringArray.length && stringArray[i] != null ? stringArray[i] : "");
        }
    }

    public void aan(nkh nkh2) {
        if (!this.cepd) {
            return;
        }
        if (nkh2 == null) {
            this.asex = null;
            if (this.aynv != null) {
                this.aynv.bew(true);
            }
            return;
        }
        int n = 2;
        if (this.aynv == null) {
            this.aynv = new kvo((kbr)this.cepb, "Journal grid row icon", new SFPoint(0, n), new SFSize(24, 24), nkh2);
            this.aal(this.aynv);
            this.asex = nkh2;
        } else if (nkh2 != this.asex) {
            this.aynv.aag(nkh2);
            this.asex = nkh2;
        }
        this.aynv.bew(false);
    }

    public void clear() {
        for (int i = 0; i < this.cepc.length; ++i) {
            this.cepc[i].bdx("");
        }
        if (this.aynv != null) {
            this.aynv.bew(true);
        }
    }
}

