// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class dfv
extends SFSessionHandler {
    protected boolean vqp = false;
    protected int[] vqq = null;
    protected int[] vqr = null;
    protected int vkw = 0;
    protected SFGUID vqs = null;
    protected SFGUID vqt = null;
    protected SFVector3 hdd = null;
    protected SFGUID nwj = null;

    public dfv(int n, boolean bl) {
        super(SFSessionConstants$SessionTypes.SESSION_CRAFTING, n, bl);
    }

    public final int iiz() {
        return this.vkw;
    }

    public final SFGUID ija() {
        return this.vqt;
    }

    public final SFVector3 ijb() {
        return this.hdd;
    }

    public final SFGUID ijc() {
        return this.nwj;
    }

    public boolean ijd() {
        return this.vqp;
    }
}

