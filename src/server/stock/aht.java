// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFSize;

public class aht {
    public final dhe axJ;
    public final SFColorRGBA axK;
    public final SFColorRGBA axL;
    public final SFComponentText$ALIGNMENT_X axM;
    public final SFComponentText$ALIGNMENT_Y axN;
    public final boolean axO;
    public final SFSize axP;
    static final /* synthetic */ boolean s;

    public aht(dhe dhe2, SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y sFComponentText$ALIGNMENT_Y, boolean bl2, SFSize sFSize) {
        if (!s && dhe2 == null) {
            throw new AssertionError();
        }
        if (!s && sFColorRGBA == null) {
            throw new AssertionError();
        }
        if (!s && sFColorRGBA2 == null) {
            throw new AssertionError();
        }
        if (!s && sFSize == null) {
            throw new AssertionError();
        }
        this.axJ = dhe2;
        this.axK = sFColorRGBA;
        this.axL = sFColorRGBA2;
        this.axM = sFComponentText$ALIGNMENT_X;
        this.axN = sFComponentText$ALIGNMENT_Y;
        this.axO = bl2;
        this.axP = sFSize;
    }

    static {
        s = !fow.class.desiredAssertionStatus();
    }
}

