// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;

public class faf
extends fbh
implements ekp {
    int nhn = -1;
    public int agfu = SFGuardTowerKOSPolicy.NeverAttack.ordinal();

    public faf() {
        super(13874);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int kma() {
        return this.agfu;
    }

    public void cke(int n) {
        this.agfu = n;
    }
}

