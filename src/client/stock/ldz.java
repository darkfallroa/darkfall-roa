// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.util.SFColorRGBA;

public class ldz {
    public final ldx bbpg;
    public final List bbph;
    static final /* synthetic */ boolean bbpi;

    public ldz(ldx ldx2, SFColorRGBA[] sFColorRGBAArray) {
        if (!bbpi && ldx2 == null) {
            throw new AssertionError();
        }
        if (!bbpi && sFColorRGBAArray == null) {
            throw new AssertionError();
        }
        if (!bbpi && sFColorRGBAArray.length <= 0) {
            throw new AssertionError();
        }
        this.bbpg = ldx2;
        this.bbph = Collections.unmodifiableList(Arrays.asList(sFColorRGBAArray));
    }

    static {
        bbpi = !ldy.class.desiredAssertionStatus();
    }
}

