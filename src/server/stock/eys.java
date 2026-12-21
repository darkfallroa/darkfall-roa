// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;

public class eys
extends flv
implements hcz {
    private static final djs Out = djs.esX;

    @Override
    public void w() {
        this.aKM();
    }

    public final void aKM() {
        this.hV(false);
    }

    public final void hV(boolean bl2) {
        Collection collection = this.aQP();
        if (bl2) {
            this.clear();
        }
        for (hcz hcz2 : collection) {
            if (hip.icW) {
                try {
                    hcz2.w();
                }
                catch (Throwable throwable) {
                    Out.a(throwable);
                }
                continue;
            }
            hcz2.w();
        }
    }
}

