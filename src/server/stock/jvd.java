// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.util.SFGUID;

public class jvd
extends jnc
implements hbm {
    int bu = -1;
    public int jhl = SFGuardTowerKOSPolicy.NeverAttack.ordinal();
    public SFGUID kc = null;

    jvd() {
        super(13871);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int bVd() {
        return this.jhl;
    }

    public void FS(int n2) {
        this.jhl = n2;
    }

    public SFGUID eg() {
        return this.kc;
    }

    public void q(SFGUID sFGUID) {
        this.kc = sFGUID;
    }
}

