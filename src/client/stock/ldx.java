// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFSize;

public class ldx {
    public final kod bbov;
    public final SFDimension bbow;
    public final nkh bbox;
    public final nkh bboy;
    public final nkh bboz;
    public final SFColorRGBA bbpa;
    public final nkh bbpb;
    public final SFSize bbpc;
    static final /* synthetic */ boolean bbpd;

    public ldx(kod kod2, SFDimension sFDimension, nkh nkh2, nkh nkh3, nkh nkh4, SFColorRGBA sFColorRGBA, nkh nkh5, SFSize sFSize) {
        if (!bbpd && kod2 == null) {
            throw new AssertionError();
        }
        if (!bbpd && nkh2 == null) {
            throw new AssertionError();
        }
        if (!bbpd && nkh3 == null) {
            throw new AssertionError();
        }
        if (!bbpd && nkh4 == null) {
            throw new AssertionError();
        }
        if (!bbpd && sFColorRGBA == null) {
            throw new AssertionError();
        }
        if (!bbpd && nkh5 == null) {
            throw new AssertionError();
        }
        if (!bbpd && sFSize == null) {
            throw new AssertionError();
        }
        this.bbov = kod2;
        this.bbow = sFDimension;
        this.bbox = nkh2;
        this.bboy = nkh3;
        this.bboz = nkh4;
        this.bbpa = sFColorRGBA;
        this.bbpb = nkh5;
        this.bbpc = sFSize;
    }

    static {
        bbpd = !ldp.class.desiredAssertionStatus();
    }
}

