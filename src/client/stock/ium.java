// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class ium {
    public final nkh asdh;
    public final SFColorRGBA asdi;
    public final nkh asdj;
    public final SFColorRGBA asdk;
    static final /* synthetic */ boolean asdl;

    public ium(nkh nkh2, SFColorRGBA sFColorRGBA, nkh nkh3, SFColorRGBA sFColorRGBA2) {
        if (!asdl && nkh2 == null) {
            throw new AssertionError();
        }
        if (!asdl && sFColorRGBA == null) {
            throw new AssertionError();
        }
        if (!asdl && nkh3 == null) {
            throw new AssertionError();
        }
        if (!asdl && sFColorRGBA2 == null) {
            throw new AssertionError();
        }
        this.asdh = nkh2;
        this.asdi = sFColorRGBA;
        this.asdj = nkh3;
        this.asdk = sFColorRGBA2;
    }

    static {
        asdl = !iuk.class.desiredAssertionStatus();
    }
}

