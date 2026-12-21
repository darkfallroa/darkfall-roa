// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;

public class gxg {
    public static final List dpp;
    public final chz bkK;
    public final String Name;
    static final /* synthetic */ boolean s;

    public gxg(chz chz2, String string) {
        if (!s && chz2 == null) {
            throw new AssertionError();
        }
        if (!s && string == null) {
            throw new AssertionError();
        }
        if (!s && !eoq.ij(string)) {
            throw new AssertionError();
        }
        this.bkK = chz2;
        this.Name = string;
    }

    public String toString() {
        return super.toString() + ":" + this.Name + ":" + this.bkK.toString();
    }

    static {
        s = !dvn.class.desiredAssertionStatus();
        dpp = Collections.emptyList();
    }
}

