// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;
import spenefett.util.SFGUID;

public class ayb
extends flj
implements hbm {
    public int bu = -1;
    private int boV = 0;
    public SFGUID bp = null;
    public SFGUID OB = null;
    public SFGUID boW = null;
    public SFGUID[] boX = null;

    ayb() {
        super(20993);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFStateObjectConstants$CompositeStateObjectTypes Gp() {
        return SFStateObjectConstants$CompositeStateObjectTypes.getCompositeStateObjectType(this.boV);
    }

    public void a(SFStateObjectConstants$CompositeStateObjectTypes sFStateObjectConstants$CompositeStateObjectTypes) {
        this.boV = sFStateObjectConstants$CompositeStateObjectTypes.ordinal();
    }
}

