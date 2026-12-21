// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dsp
extends flv {
    private static final djs Out = djs.esX;

    public final boolean aud() {
        for (kii kii2 : this.aQP()) {
            if (hip.icW) {
                try {
                    if (!kii2.cO()) continue;
                    return true;
                }
                catch (Throwable throwable) {
                    Out.a(throwable);
                    continue;
                }
            }
            if (!kii2.cO()) continue;
            return true;
        }
        return false;
    }
}

