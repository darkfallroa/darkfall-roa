// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.util.SFGUID;

public class fac
extends fbh
implements ekp {
    int nhn = -1;
    public int abor = SFGuardTowerKOSPolicy.NeverAttack.ordinal();
    public SFGUID aglw = null;

    fac() {
        super(13871);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int kuq() {
        return this.abor;
    }

    public void ckx(int n) {
        this.abor = n;
    }

    public SFGUID ktz() {
        return this.aglw;
    }

    public void bgq(SFGUID sFGUID) {
        this.aglw = sFGUID;
    }
}

