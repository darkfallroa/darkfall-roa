// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class dfy
extends SFSessionHandler {
    protected int vqx = 0;
    protected SFGUID vqy = null;
    protected SFVector3 hdd = null;

    public dfy(int n, boolean bl) {
        super(SFSessionConstants$SessionTypes.SESSION_ENCHANTING, n, bl);
    }

    public final SFVector3 ijh() {
        return this.hdd;
    }
}

