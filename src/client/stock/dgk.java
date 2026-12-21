// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class dgk
extends SFSessionHandler {
    protected SFGUID sjl = null;
    protected SFVector3 vsj = null;

    public dgk(int n, boolean bl) {
        super(SFSessionConstants$SessionTypes.SESSION_STORAGE, n, bl);
    }
}

