// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;

public class lsv {
    public final lzk ltF;
    public final SFColorRGBA ltG;
    public final lzk jbc;
    public final SFColorRGBA jjo;
    public final SFPoint ltH;
    public final SFPoint ltI;
    static final /* synthetic */ boolean s;

    public lsv(lzk lzk2, SFColorRGBA sFColorRGBA, lzk lzk3, SFColorRGBA sFColorRGBA2, SFPoint sFPoint, SFPoint sFPoint2) {
        if (!s && lzk2 == null) {
            throw new AssertionError();
        }
        if (!s && sFColorRGBA == null) {
            throw new AssertionError();
        }
        this.ltF = lzk2;
        this.ltG = sFColorRGBA;
        this.jbc = lzk3;
        this.jjo = sFColorRGBA2;
        this.ltH = sFPoint;
        this.ltI = sFPoint2;
    }

    static {
        s = !bhz.class.desiredAssertionStatus();
    }
}

