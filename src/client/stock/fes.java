// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;
import spenefett.util.SFGUID;

public class fes
extends feu
implements ekp {
    public int nhn = -1;
    private int ahcj = 0;
    public SFGUID dho = null;
    public SFGUID eiy = null;
    public SFGUID drz = null;
    public SFGUID[] ahck = null;

    fes() {
        super(20993);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFStateObjectConstants$CompositeStateObjectTypes kxd() {
        return SFStateObjectConstants$CompositeStateObjectTypes.getCompositeStateObjectType(this.ahcj);
    }

    public void aaa(SFStateObjectConstants$CompositeStateObjectTypes sFStateObjectConstants$CompositeStateObjectTypes) {
        this.ahcj = sFStateObjectConstants$CompositeStateObjectTypes.ordinal();
    }
}

