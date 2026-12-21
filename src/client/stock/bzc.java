// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGameTime;

public abstract class bzc
extends cgf
implements cgj,
cqp {
    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
        if (sFPhysicalObject instanceof cyj) {
            this.aaa((cyj)sFPhysicalObject);
        } else assert (false) : "Unknown PO";
    }

    @Override
    public boolean aab(SFPhysicalObject sFPhysicalObject, afu afu2) {
        return true;
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
    }

    public void aaa(cyj cyj2) {
        nhv.aav(5, "SFGunManager", "handleDeadGun() THIS SHOULD NEVER BE CALLED. ");
    }
}

