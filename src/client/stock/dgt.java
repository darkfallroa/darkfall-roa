// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class dgt
extends SFSessionHandler {
    protected SFGUID vtm = null;
    protected SFVector3 gkx = null;
    protected boolean vtn = false;
    protected SFGUID nwj = null;

    public dgt(int n, boolean bl) {
        super(SFSessionConstants$SessionTypes.SESSION_VENDOR, n, bl);
    }
}

