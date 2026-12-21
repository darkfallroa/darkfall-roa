// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.response.SFResponseBase;

public abstract class dt
extends esw {
    protected int ge;
    protected final boolean gf = hip.bqz() || hip.bqA() || hip.iep;
    protected SFEnvironmentObjectTypes gg;

    public abstract Object C(int var1);

    public abstract void a(int var1, Object var2);

    public void cg() {
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() != 1792) {
            super.receiveResponse(sFResponseBase);
        }
    }

    public final SFEnvironmentObjectTypes ch() {
        return this.gg;
    }

    public void ci() {
    }
}

