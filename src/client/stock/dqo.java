// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.useableobject.SFGunTank;
import spenefett.util.SFGameTime;

public class dqo
extends cgf
implements cgj,
cqp {
    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public boolean aab(SFPhysicalObject sFPhysicalObject, afu afu2) {
        return true;
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
        if (sFPhysicalObject instanceof cyj) {
            this.aaa((cyj)sFPhysicalObject);
        } else if (sFPhysicalObject instanceof SFGunTank) {
            this.aaa((SFGunTank)sFPhysicalObject);
        } else assert (false) : "Unknown PO";
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
    }

    public void aaa(cyj cyj2) {
    }

    public void aaa(SFGunTank sFGunTank) {
    }
}

