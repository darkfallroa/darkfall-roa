// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public abstract class faz {
    private SFObjectStateConstants$ControllerTypes fUc = null;

    public faz(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes) {
        this.fUc = sFObjectStateConstants$ControllerTypes;
    }

    public final SFObjectStateConstants$ControllerTypes aLO() {
        return this.fUc;
    }

    public abstract SFObjectStateConstants$ActiveDirectionTypes a(boolean[] var1);

    protected final String cM(int n2) {
        return arc.cM(n2);
    }
}

