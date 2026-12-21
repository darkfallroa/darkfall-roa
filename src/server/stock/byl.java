// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;

public class byl
extends gxg {
    public static final List dpp;
    public final iya dpq;
    static final /* synthetic */ boolean s;

    public byl(chz chz2, String string, iya iya2) {
        super(chz2, string);
        if (!s && !iya2.c(chz2)) {
            throw new AssertionError();
        }
        if (!s && !chz2.e(iya2)) {
            throw new AssertionError();
        }
        this.dpq = iya2;
    }

    public byl(chz chz2, String string) {
        this(chz2, string, chz2.aeg());
    }

    static {
        s = !fse.class.desiredAssertionStatus();
        dpp = Collections.emptyList();
    }
}

