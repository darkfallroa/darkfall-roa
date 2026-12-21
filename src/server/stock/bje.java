// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$BankTypes;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class bje
extends cbg {
    protected SFSessionConstants$BankTypes cvi = null;
    protected SFGUID aNR = null;
    protected SFVector3 cvj = null;

    public bje(int n2, boolean bl2) {
        super(SFSessionConstants$SessionTypes.SESSION_BANK, n2, bl2);
    }

    public final SFGUID Oc() {
        return this.aNR;
    }
}

