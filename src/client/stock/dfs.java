// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$BankTypes;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class dfs
extends SFSessionHandler {
    protected SFSessionConstants$BankTypes vpt = null;
    protected SFGUID odh = null;
    protected SFVector3 vpu = null;

    public dfs(int n, boolean bl) {
        super(SFSessionConstants$SessionTypes.SESSION_BANK, n, bl);
    }

    public final SFGUID iir() {
        return this.odh;
    }
}

