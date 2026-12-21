// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;

public class evu
extends ewy {
    int agfu = SFGuardTowerKOSPolicy.NeverAttack.ordinal();

    evu() {
        super(18712);
    }

    public int kma() {
        return this.agfu;
    }

    public void cke(int n) {
        this.agfu = n;
    }
}

