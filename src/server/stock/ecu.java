// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;

class ecu
implements aps {
    final /* synthetic */ jpn feS;

    ecu(jpn jpn2) {
        this.feS = jpn2;
    }

    public void a(ljx ljx2) {
        ffu[] ffuArray = ljx2.ctV;
        if (ffuArray == null) {
            ffuArray = new ffu[]{};
        }
        jpn.a(this.feS, Collections.unmodifiableList(Arrays.asList(ffuArray)));
        jpn.a(this.feS).aKM();
    }
}

