// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDirection1D;

class ibv
implements ndn {
    final /* synthetic */ iav apnc;

    ibv(iav iav2) {
        this.apnc = iav2;
    }

    @Override
    public final boolean lwu() {
        this.apnc.aaa(SFDirection1D.BACKWARD, true, true);
        return true;
    }
}

