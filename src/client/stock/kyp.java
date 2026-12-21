// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFSize;

public class kyp {
    public final kbp batz;
    public final SFColorRGBA baua;
    public final SFColorRGBA baub;
    public final SFComponentText$ALIGNMENT_X bauc;
    public final SFComponentText$ALIGNMENT_Y baud;
    public final boolean baue;
    public final SFSize bauf;
    static final /* synthetic */ boolean baug;

    public kyp(kbp kbp2, SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y sFComponentText$ALIGNMENT_Y, boolean bl, SFSize sFSize) {
        if (!baug && kbp2 == null) {
            throw new AssertionError();
        }
        if (!baug && sFColorRGBA == null) {
            throw new AssertionError();
        }
        if (!baug && sFColorRGBA2 == null) {
            throw new AssertionError();
        }
        if (!baug && sFSize == null) {
            throw new AssertionError();
        }
        this.batz = kbp2;
        this.baua = sFColorRGBA;
        this.baub = sFColorRGBA2;
        this.bauc = sFComponentText$ALIGNMENT_X;
        this.baud = sFComponentText$ALIGNMENT_Y;
        this.baue = bl;
        this.bauf = sFSize;
    }

    static {
        baug = !kyo.class.desiredAssertionStatus();
    }
}

