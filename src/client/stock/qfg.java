// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qfg
extends kgd {
    public static final int ceib = 30;
    private static final int ceic = 8;
    private static final int ceid = 6;
    private static final int ceie = 90;
    private static final int ceif = 120;
    private static final int ceig = 90;
    private final SFGuiDarkfall ceih;
    private final SFComponentText ceii;
    private final SFComponentText ceij;
    private final lfp ceik;
    private final lfp ceil;
    final qfj ceim;
    private boolean aycg = false;
    SFGUID cein;
    boolean ceio;
    boolean ceip;
    private final kwy ceiq = new kwz(new kbp("Arial", 11, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ceir = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final ndk ceis = new qfh(this);
    private final ndk ceit = new qfi(this);

    public qfg(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, qfj qfj2) {
        super(sFGuiDarkfall, "House tenant item", sFPoint, sFSize);
        this.ceih = sFGuiDarkfall;
        this.ceim = qfj2;
        int n = sFSize.W;
        int n2 = n - 90;
        int n3 = n2 - 8 - 120;
        int n4 = n3 - 8 - 90;
        int n5 = Math.max(0, n4 - 6 - 8);
        this.ceii = new SFComponentText(sFGuiDarkfall, null, new SFPoint(6, 0), new SFSize(n5, 30), this.ceiq, "");
        this.aal(this.ceii);
        this.ceij = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n4, 0), new SFSize(90, 30), this.ceir, "");
        this.aal(this.ceij);
        this.ceik = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n3, 3), new SFSize(120, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "");
        this.aal(this.ceik);
        this.ceil = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n2, 3), new SFSize(90, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.ceuq.fjh());
        this.aal(this.ceil);
        if (this.ceim != null) {
            this.ceik.pti().aaa(true, this.ceis);
            this.ceil.pti().aaa(true, this.ceit);
            this.aycg = true;
        }
        this.pex();
    }

    public void aaa(String string, SFGUID sFGUID, boolean bl, boolean bl2) {
        this.cein = sFGUID;
        this.ceio = bl;
        this.ceip = bl2;
        if (this.ceii != null) {
            this.ceii.bdx(string == null ? "" : string);
        }
        if (this.ceij != null) {
            this.ceij.bdx(nfb.ceus.fjh() + ": " + (bl ? nfb.ceut.fjh() : nfb.ceuu.fjh()));
        }
        if (this.ceik != null) {
            this.ceik.setText(bl ? nfb.ceuw.fjh() : nfb.ceuv.fjh());
            this.ceik.bew(!bl2);
        }
        if (this.ceil != null) {
            this.ceil.bew(!bl2);
        }
        this.bew(false);
    }

    public void pex() {
        this.cein = null;
        this.ceio = false;
        this.ceip = false;
        if (this.ceii != null) {
            this.ceii.bdx("");
        }
        if (this.ceij != null) {
            this.ceij.bdx("");
        }
        if (this.ceik != null) {
            this.ceik.bew(true);
        }
        if (this.ceil != null) {
            this.ceil.bew(true);
        }
        this.bew(true);
    }

    @Override
    public void cne() {
        super.cne();
        if (this.aycg) {
            if (this.ceik != null) {
                this.ceik.pti().aaa(false, this.ceis);
            }
            if (this.ceil != null) {
                this.ceil.pti().aaa(false, this.ceit);
            }
            this.aycg = false;
        }
    }
}

