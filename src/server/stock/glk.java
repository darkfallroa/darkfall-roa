// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;

public class glk
extends lxm {
    int fqU = SFGuardTowerKOSPolicy.NeverAttack.ordinal();

    glk() {
        super(18712);
    }

    public int aEk() {
        return this.fqU;
    }

    public void qE(int n2) {
        this.fqU = n2;
    }
}

