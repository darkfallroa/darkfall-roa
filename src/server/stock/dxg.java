// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class dxg
extends cbg {
    protected int eso = 0;
    protected SFGUID esp = null;
    protected SFVector3 ako = null;

    public dxg(int n2, boolean bl2) {
        super(SFSessionConstants$SessionTypes.SESSION_ENCHANTING, n2, bl2);
    }

    public final SFVector3 adr() {
        return this.ako;
    }
}

