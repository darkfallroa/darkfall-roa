// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;

public abstract class crv
extends SFPhysicalObject
implements cgj {
    public crv(boolean bl, int n) {
        super(bl);
        this.ObjectType = n;
    }

    protected abstract void gye();

    protected abstract void gyf();
}

