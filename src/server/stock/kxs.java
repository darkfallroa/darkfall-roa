// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.util.SFColorRGBA;

public class kxs {
    public final gyk baf;
    public final List kPm;
    static final /* synthetic */ boolean s;

    public kxs(gyk gyk2, SFColorRGBA[] sFColorRGBAArray) {
        if (!s && gyk2 == null) {
            throw new AssertionError();
        }
        if (!s && sFColorRGBAArray == null) {
            throw new AssertionError();
        }
        if (!s && sFColorRGBAArray.length <= 0) {
            throw new AssertionError();
        }
        this.baf = gyk2;
        this.kPm = Collections.unmodifiableList(Arrays.asList(sFColorRGBAArray));
    }

    static {
        s = !hrr.class.desiredAssertionStatus();
    }
}

