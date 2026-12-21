// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kgt
extends kgd {
    public static final int aycy = 26;
    private static final int aycz = 80;
    private static final int ayda = 80;
    private static final int aydb = 8;
    private static final int aydc = 12;
    private final SFComponentText aydd;
    private final lfp ayde;
    private final lfp aydf;
    int ayce = 0;
    String aycc = null;
    String aycd = null;
    final kgw aydg;
    final kgw aydh;
    private boolean aydi = false;
    private boolean aydj = false;
    private final kwy aydk = new kwz(new kbp("Arial", 11, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final ndk aydl = new kgu(this);
    private final ndk aydm = new kgv(this);

    public kgt(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, String string, String string2, kgw kgw2, kgw kgw3) {
        super(sFGuiDarkfall, "Friend request item", sFPoint, sFSize);
        this.aydg = kgw2;
        this.aydh = kgw3;
        boolean bl = string2 != null && string2.length() > 0 && kgw3 != null;
        int n = sFSize.W;
        int n2 = 80 + (bl ? 88 : 0) + 8;
        int n3 = Math.max(0, n - n2 - 12);
        this.aydd = new SFComponentText(sFGuiDarkfall, null, new SFPoint(12, 0), new SFSize(n3, 26), this.aydk, "");
        this.aal(this.aydd);
        int n4 = 12 + n3 + 8;
        this.ayde = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n4, 2), new SFSize(80, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, string == null ? "" : string);
        this.aal(this.ayde);
        if (bl) {
            int n5 = n4 + 80 + 8;
            this.aydf = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n5, 2), new SFSize(80, 22), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, string2);
            this.aal(this.aydf);
        } else {
            this.aydf = null;
        }
        if (this.aydg != null) {
            this.ayde.pti().aaa(true, this.aydl);
            this.aydi = true;
        }
        if (this.aydf != null && this.aydh != null) {
            this.aydf.pti().aaa(true, this.aydm);
            this.aydj = true;
        }
        this.pex();
    }

    public void aax(int n, String string) {
        if (string == null) {
            string = "";
        }
        this.ayce = n;
        String[] stringArray = khk.bde(string);
        if (stringArray != null) {
            this.aycc = stringArray[0];
            this.aycd = stringArray[1];
        } else {
            this.aycc = null;
            this.aycd = null;
        }
        if (this.aydd != null) {
            this.aydd.bdx(string);
        }
        if (this.ayde != null) {
            this.ayde.bew(this.ayce <= 0);
        }
        if (this.aydf != null) {
            this.aydf.bew(this.ayce <= 0);
        }
        this.bew(false);
    }

    public void pex() {
        this.ayce = 0;
        this.aycc = null;
        this.aycd = null;
        if (this.aydd != null) {
            this.aydd.bdx("");
        }
        if (this.ayde != null) {
            this.ayde.bew(true);
        }
        if (this.aydf != null) {
            this.aydf.bew(true);
        }
        this.bew(true);
    }

    @Override
    public void cne() {
        super.cne();
        if (this.aydi && this.ayde != null) {
            this.ayde.pti().aaa(false, this.aydl);
            this.aydi = false;
        }
        if (this.aydj && this.aydf != null) {
            this.aydf.pti().aaa(false, this.aydm);
            this.aydj = false;
        }
    }
}

