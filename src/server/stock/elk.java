// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;

public class elk
extends jnc
implements hbm {
    int bu = -1;
    public int fqU = SFGuardTowerKOSPolicy.NeverAttack.ordinal();

    public elk() {
        super(13874);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int aEk() {
        return this.fqU;
    }

    public void qE(int n2) {
        this.fqU = n2;
    }
}

