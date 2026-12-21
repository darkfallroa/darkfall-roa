// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class cgf
extends cbg {
    protected boolean akj = false;
    protected int[] akk = null;
    protected int akl = 0;
    protected SFGUID akm = null;
    protected SFGUID akn = null;
    protected SFVector3 ako = null;

    public cgf(int n2, boolean bl2) {
        super(SFSessionConstants$SessionTypes.SESSION_CRAFTING, n2, bl2);
    }

    public final int adp() {
        return this.akl;
    }

    public final SFGUID adq() {
        return this.akn;
    }

    public final SFVector3 adr() {
        return this.ako;
    }
}

