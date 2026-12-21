// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

public class dbj
extends epa {
    public dbj() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.GANK_CREATURE;
    }

    @Override
    public void a(int n2, ayz ayz2) {
        assert (ayz2 != null);
        boolean bl2 = this.b(ayz2);
        if (bl2) {
            sc sc2 = (sc)this.MessageDelegator.a(12806, this.GUID, ayz2.TargetObjectGUID);
            sc2.ND = 3;
            sc2.NF = 3;
            sc2.IW = ayz2.IW;
            sc2.NG = ayz2.NG;
            this.MessageDelegator.x(sc2);
        }
        if (ayz2.Cq()) {
            this.a(ayz2, bl2);
        }
        this.aAC();
    }

    private boolean b(ayz ayz2) {
        kof kof2 = this.MessageDelegator.br(ayz2.TargetObjectGUID);
        if (kof2 == null) {
            dkh.c(5, "SFGankCreatureFO", "canGankObject() Could not find object " + ayz2.TargetObjectGUID);
            return false;
        }
        if (!(kof2 instanceof beo)) {
            dkh.c(5, "SFGankCreatureFO", "canGankObject() Object " + ayz2.TargetObjectGUID + " is not a playerobjectserver but: " + kof2.getClass().getName());
            return false;
        }
        keb keb2 = ((beo)kof2).cdd().LI();
        if (keb2.bBF() != 2) {
            return false;
        }
        beo beo2 = (beo)kof2;
        if (beo2.aup().jr(10928) && beo2.aup().pr(10928)) {
            dkh.c(2, "SFGankCreatureFO", "canGankObject() Object " + ayz2.TargetObjectGUID + " has newbie protection.");
            return false;
        }
        return true;
    }
}

