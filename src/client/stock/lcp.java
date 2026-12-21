// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFColorRGBA;

public class lcp {
    public final kod bbjh;
    public final SFColorRGBA bbji;
    public final njs bbjj;
    public final njs bbjk;
    public final njs bbjl;
    public final njs bbjm;
    static final /* synthetic */ boolean bbjn;

    public lcp(kod kod2, SFColorRGBA sFColorRGBA, njs njs2, njs njs3, njs njs4, njs njs5) {
        if (!bbjn && kod2 == null) {
            throw new AssertionError();
        }
        if (!bbjn && sFColorRGBA == null) {
            throw new AssertionError();
        }
        if (!bbjn && njs2 == null) {
            throw new AssertionError();
        }
        if (!bbjn && njs3 == null) {
            throw new AssertionError();
        }
        if (!bbjn && njs4 == null) {
            throw new AssertionError();
        }
        if (!bbjn && njs5 == null) {
            throw new AssertionError();
        }
        this.bbjh = kod2;
        this.bbji = sFColorRGBA;
        this.bbjj = njs2;
        this.bbjk = njs3;
        this.bbjl = njs4;
        this.bbjm = njs5;
    }

    static {
        bbjn = !SFControlButton.class.desiredAssertionStatus();
    }
}

