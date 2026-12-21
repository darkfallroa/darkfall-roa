// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dgb
extends SFSessionHandler {
    protected SFGUID vrc = null;
    protected SFGUID vrd = null;
    protected SFVector3 vre = null;

    dgb(int n, boolean bl) {
        super(SFSessionConstants$SessionTypes.SESSION_MARKET, n, bl);
    }

    public final SFGUID ijk() {
        return this.vrc;
    }

    public final SFGUID ijl() {
        return this.vrd;
    }
}

