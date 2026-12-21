// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

final class qot {
    final akh cgun;
    final ArrayList cguo;
    int edw;
    int cgup;
    int cguq;
    boolean cgur;

    qot(akh akh2) {
        this.cgun = akh2;
        this.cguo = new ArrayList(akh2.bgi().keySet());
    }

    void veh() {
        this.cguo.clear();
        this.cguo.addAll(this.cgun.bgi().keySet());
        this.edw = 0;
        this.cgup = 0;
        this.cguq = 0;
        this.cgur = false;
    }
}

