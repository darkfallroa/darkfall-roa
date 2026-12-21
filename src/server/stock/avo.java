// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class avo
extends cbg {
    protected SFGUID bkS = null;
    protected SFVector3 bkT = null;

    public avo(int n2, boolean bl2) {
        super(SFSessionConstants$SessionTypes.SESSION_STORAGE, n2, bl2);
    }
}

