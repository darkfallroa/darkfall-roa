// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

class ime
implements ndk {
    final /* synthetic */ ilx aqxs;

    ime(ilx ilx2) {
        this.aqxs = ilx2;
    }

    @Override
    public final void observeEvent() {
        hsf hsf2;
        Object var1_1 = null;
        Map map2 = this.aqxs.ncv().aofz.oet();
        if (map2 != null) {
            // empty if block
        }
        if ((hsf2 = this.aqxs.ncu()) == null) {
            return;
        }
        this.aqxs.aaa(hsf2);
    }
}

