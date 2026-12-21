// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

class sjw
implements ndq {
    final /* synthetic */ sjs cwku;

    sjw(sjs sjs2) {
        this.cwku = sjs2;
    }

    public void acq(Map map2) {
        if (sjs.cwjb == null || map2 == null) {
            return;
        }
        if (!String.valueOf(sjs.cwjb).equals(map2.get("resource"))) {
            return;
        }
        this.cwku.cwjz = map2;
        this.cwku.vdp();
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.acq((Map)object);
    }
}

