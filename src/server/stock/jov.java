// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.util.SFGUID;

public abstract class jov
extends cbg {
    protected boolean dGS = false;
    protected SFGUID dGT = null;
    protected SFGUID dGU = null;
    protected String dGV = null;

    public jov(int n2, boolean bl2) {
        super(SFSessionConstants$SessionTypes.SESSION_TRADING, n2, bl2);
    }

    public final boolean bTe() {
        return this.dGS;
    }

    public final SFGUID bTf() {
        return this.dGU;
    }
}

