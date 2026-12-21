// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFVector3;

public class hpi
extends esw {
    private final hdb bwS;
    private Map iuu = kvs.cgz();
    private static dux Xl = hsj.bvK();

    public hpi(hdb hdb2) {
        this.bwS = hdb2;
    }

    public hdb bub() {
        return this.bwS;
    }

    public void a(jmz jmz2) {
        if (jmz2 == null) {
            dkh.c(5, "SFSkillTargetManager", "addAdditionalListener() Listener is null.");
            return;
        }
        if (jmz2.gQ() <= 0) {
            dkh.c(5, "SFSkillTargetManager", "addAdditionalListener() SkillType is invalid.");
            return;
        }
        cmz cmz2 = (cmz)this.iuu.get(jmz2.gQ());
        if (cmz2 == null) {
            dkh.c(5, "SFSkillTargetManager", "addAdditionalListener() No targetsession found for skill '" + Xl.getName(jmz2.gQ()) + "'");
            return;
        }
        cmz2.a(jmz2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (!this.iuu.isEmpty()) {
            for (cmz cmz2 : this.iuu.values()) {
                cmz2.ahM().bcl();
            }
        }
    }

    public void a(dud dud2, htj object, SFVector3 sFVector3, jei jei2, boolean bl2) {
        Object object2;
        Object object3;
        if (dud2 == null) {
            dkh.c(5, "SFSkillTargetManager", "findTarget() Listener is null.");
            return;
        }
        if (object == null) {
            dkh.c(5, "SFSkillTargetManager", "findTarget() TargetInfo is null.");
            return;
        }
        if (sFVector3 == null) {
            dkh.c(5, "SFSkillTargetManager", "findTarget() MeshObjectPosition is null.");
            return;
        }
        if (jei2 == null) {
            dkh.c(5, "SFSkillTargetManager", "findTarget() MeshObjectRotation is null.");
            return;
        }
        Object object4 = (cmz)this.iuu.get(dud2.gQ());
        if (object4 != null) {
            dkh.c(5, "SFSkillTargetManager", "findTarget() Skill '" + dud2.getSkillName() + "' already has a targetsession running.");
            dkh.c(5, "SFSkillTargetManager", "findTarget() " + ((cmz)object4).ahM());
            return;
        }
        if (object instanceof fdl) {
            object3 = (fdl)object;
            object = this.bwS.bWI().iH().LI().bXY() ? ((fdl)object3).fXD : ((fdl)object3).fXE;
        }
        if (this.bwS.bWI() instanceof imz && (object2 = (fjj)((imz)(object3 = (imz)this.bwS.bWI())).bGG()) != null && (Xl.isDescendant(dud2.gQ(), arc.aRS) || Xl.isDescendant(dud2.gQ(), arc.aRQ))) {
            ((fjj)object2).dzf = false;
            object = object2;
            sFVector3 = this.bwS.bWI().bu().getPosition();
        }
        object3 = null;
        switch (((htj)object).izf) {
            case TARGETINFO_DISC: {
                object2 = new hit();
                object3 = new ksp(this, (hit)object2);
                object4 = object2;
                break;
            }
            case TARGETINFO_LINE: {
                object2 = (idw)object;
                if (((idw)object2).iMb) {
                    hit hit2 = new hit();
                    object3 = new bpl(this, hit2);
                    object4 = hit2;
                    break;
                }
                art art2 = new art();
                object3 = new fhk(this, art2);
                object4 = art2;
                break;
            }
            case TARGETINFO_MOUNT: {
                object2 = new hit();
                object3 = new enb(this, (hit)object2);
                object4 = object2;
                break;
            }
            case TARGETINFO_SPHERE: {
                object2 = new hit();
                object3 = new kr(this, (hit)object2);
                object4 = object2;
                break;
            }
            case TARGETINFO_WHIRLWIND: {
                object2 = new hit();
                object3 = new cbb(this, (hit)object2);
                object4 = object2;
                break;
            }
            default: {
                dkh.c(5, "SFSkillTargetManager", "findTarget() Invalid TargetInfoType: " + (Object)((Object)((htj)object).izf));
                assert (false);
                return;
            }
        }
        ((cmz)object4).a((gea)object3);
        ((cmz)object4).b((htj)object);
        ((cmz)object4).ak(sFVector3);
        ((cmz)object4).t(jei2);
        ((cmz)object4).eD(bl2);
        ((cmz)object4).lR(dud2.BO());
        ((cmz)object4).a(dud2);
        ((kof)object3).setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a((kof)object3);
        this.iuu.put(dud2.gQ(), object4);
    }

    public jei zY(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillTargetManager", "getMeshObjectRotation() SkillType is invalid.");
            return null;
        }
        cmz cmz2 = (cmz)this.iuu.get(n2);
        if (cmz2 == null) {
            dkh.c(5, "SFSkillTargetManager", "getMeshObjectRotation() No targetsession found for skill '" + Xl.getName(n2) + "' with skilltype=" + n2);
            return null;
        }
        return cmz2.ahO();
    }

    public void zZ(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillTargetManager", "notifySkillFinished() SkillType is invalid.");
            return;
        }
        cmz cmz2 = (cmz)this.iuu.remove(n2);
        if (cmz2 == null) {
            dkh.c(5, "SFSkillTargetManager", "notifySkillFinished() No targetsession found for skill '" + Xl.getName(n2) + "' with skilltype=" + n2);
            return;
        }
        this.MessageDelegator.bv(cmz2.ahM().getGUID());
    }

    public void Aa(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillTargetManager", "notifySkillFoundNoValidTargetObject() SkillType is invalid.");
            return;
        }
        cmz cmz2 = (cmz)this.iuu.get(n2);
        if (cmz2 == null) {
            dkh.c(5, "SFSkillTargetManager", "notifySkillFoundNoValidTargetObject() No targetsession found for skill '" + Xl.getName(n2) + "' with skilltype=" + n2);
            assert (false);
            return;
        }
        if (cmz2.ahR() != null) {
            jmz[] jmzArray = cmz2.ahR();
            int n3 = jmzArray.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                jmzArray[i2].bcn();
            }
        }
    }

    public void a(int n2, lrp lrp2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillTargetManager", "notifySkillFoundValidTargetObject() SkillType is invalid.");
            return;
        }
        if (lrp2 == null) {
            dkh.c(5, "SFSkillTargetManager", "notifySkillFoundValidTargetObject() TargetObjectInfo is null.");
            return;
        }
        cmz cmz2 = (cmz)this.iuu.get(n2);
        if (cmz2 == null) {
            dkh.c(5, "SFSkillTargetManager", "notifySkillFoundValidTargetObject() No targetsession found for skill '" + Xl.getName(n2) + "' with skilltype=" + n2);
            assert (false);
            return;
        }
        if (cmz2.ahR() != null) {
            jmz[] jmzArray = cmz2.ahR();
            int n3 = jmzArray.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                jmzArray[i2].c(lrp2);
            }
        }
    }

    public void Ab(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillTargetManager", "stopTargetSessionForSkill() SkillType is invalid.");
            return;
        }
        cmz cmz2 = (cmz)this.iuu.remove(n2);
        if (cmz2 != null) {
            this.MessageDelegator.bv(cmz2.ahM().getGUID());
        }
    }
}

