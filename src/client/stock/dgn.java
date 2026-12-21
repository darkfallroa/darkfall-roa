// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler;
import spenefett.util.SFGUID;

public abstract class dgn
extends SFSessionHandler {
    protected boolean vsn = false;
    protected SFGUID vso = null;
    protected SFGUID vsp = null;
    protected String vsq = null;

    public dgn(int n, boolean bl) {
        super(SFSessionConstants$SessionTypes.SESSION_TRADING, n, bl);
    }

    public final boolean iks() {
        return this.vsn;
    }

    public final SFGUID ikt() {
        return this.vsp;
    }
}

