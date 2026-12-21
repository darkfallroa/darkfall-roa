// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class dlo
extends cgf {
    private final djf xlm;
    private Map xln = ner.rzk();
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public dlo(djf djf2) {
        this.xlm = djf2;
    }

    public djf ixu() {
        return this.xlm;
    }

    public void aaa(dlz dlz2) {
        if (dlz2 == null) {
            nhv.aav(5, "SFSkillTargetManager", "addAdditionalListener() Listener is null.");
            return;
        }
        if (dlz2.aod() <= 0) {
            nhv.aav(5, "SFSkillTargetManager", "addAdditionalListener() SkillType is invalid.");
            return;
        }
        dly dly2 = (dly)this.xln.get(dlz2.aod());
        if (dly2 == null) {
            nhv.aav(5, "SFSkillTargetManager", "addAdditionalListener() No targetsession found for skill '" + kps.dww(dlz2.aod()) + "'");
            return;
        }
        dly2.aab(dlz2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (!this.xln.isEmpty()) {
            for (dly dly2 : this.xln.values()) {
                dly2.iye().ixx();
            }
        }
    }

    public void aaa(dma dma2, dnx object, SFVector3 sFVector3, nir nir2, boolean bl, dml dml2) {
        Object object2;
        Object object3;
        Object object4;
        if (dma2 == null) {
            nhv.aav(5, "SFSkillTargetManager", "findTarget() Listener is null.");
            return;
        }
        if (object == null) {
            nhv.aav(5, "SFSkillTargetManager", "findTarget() TargetInfo is null.");
            return;
        }
        if (sFVector3 == null) {
            nhv.aav(5, "SFSkillTargetManager", "findTarget() MeshObjectPosition is null.");
            return;
        }
        if (nir2 == null) {
            nhv.aav(5, "SFSkillTargetManager", "findTarget() MeshObjectRotation is null.");
            return;
        }
        dly dly2 = (dly)this.xln.get(dma2.aod());
        if (dly2 != null) {
            nhv.aav(5, "SFSkillTargetManager", "findTarget() Skill '" + dma2.getSkillName() + "' already has a targetsession running.");
            nhv.aav(5, "SFSkillTargetManager", "findTarget() " + String.valueOf(dly2.iye()));
            return;
        }
        if (object instanceof dnz) {
            object4 = (dnz)object;
            object = this.xlm.isy().hah().goy().goe() ? ((dnz)object4).xtq : ((dnz)object4).xtr;
        }
        if (this.xlm.isy() instanceof ctm) {
            object4 = (ctm)this.xlm.isy();
            object3 = (dod)((ctm)object4).hcd();
            if (object3 != null && (kps.adz(dma2.aod(), SFSkillConstants.war) || kps.adz(dma2.aod(), SFSkillConstants.wap))) {
                ((dod)object3).nkn = false;
                object = object3;
                sFVector3 = this.xlm.isy().gdz().gav();
            }
            if (dlo.aah(this.xlm.isy(), dma2.aod())) {
                object2 = (dod)((ctm)object4).xac();
                ((dod)object2).nkn = false;
                object = object2;
                sFVector3 = this.xlm.isy().gdz().gav();
            }
        }
        object4 = null;
        object3 = this.ixu().isy();
        if (object3 instanceof cuu) {
            object2 = this.ixu().isz();
            if (object2 == null) {
                return;
            }
            object4 = ((css)object2).bes();
        }
        object2 = null;
        switch (((dnx)object).xto) {
            case TARGETINFO_DISC: {
                dmb dmb2 = new dmb();
                object2 = new dls(this, dmb2);
                dly2 = dmb2;
                break;
            }
            case TARGETINFO_LINE: {
                doa doa2 = (doa)object;
                if (doa2.xts) {
                    dmb dmb3 = new dmb();
                    object2 = new dlt(this, dmb3);
                    dly2 = dmb3;
                    break;
                }
                dmc dmc2 = new dmc();
                object2 = new dlu(this, dmc2);
                dly2 = dmc2;
                break;
            }
            case TARGETINFO_MOUNT: {
                dmb dmb4 = new dmb();
                object2 = new dlv(this, dmb4, dma2.aod(), (aiq)object4);
                dly2 = dmb4;
                break;
            }
            case TARGETINFO_SPHERE: {
                dmb dmb5 = new dmb();
                object2 = new dlw(this, dmb5);
                dly2 = dmb5;
                break;
            }
            case TARGETINFO_WHIRLWIND: {
                dmb dmb6 = new dmb();
                object2 = new dlx(this, dmb6);
                dly2 = dmb6;
                break;
            }
            default: {
                nhv.aav(5, "SFSkillTargetManager", "findTarget() Invalid TargetInfoType: " + String.valueOf((Object)((dnx)object).xto));
                assert (false);
                return;
            }
        }
        ((dlr)object2).xmo = dml2;
        dly2.aaa((dlr)object2);
        dly2.aab((dnx)object);
        dly2.afj(sFVector3);
        dly2.abg(nir2);
        dly2.arp(bl);
        dly2.cbh(dma2.ciu());
        dly2.aaa(dma2);
        ((SFObject)object2).setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)object2);
        this.xln.put(dma2.aod(), dly2);
    }

    public static boolean aah(css css2, int n) {
        if (!(css2 instanceof ctm)) {
            return false;
        }
        if (!rkj.eyl(n)) {
            return false;
        }
        return ((ctm)css2).xac() != null;
    }

    public nir bzz(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillTargetManager", "getMeshObjectRotation() SkillType is invalid.");
            return null;
        }
        dly dly2 = (dly)this.xln.get(n);
        if (dly2 == null) {
            nhv.aav(5, "SFSkillTargetManager", "getMeshObjectRotation() No targetsession found for skill '" + kps.dww(n) + "' with skilltype=" + n);
            return null;
        }
        return dly2.iyh();
    }

    public void cbd(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillTargetManager", "notifySkillFinished() SkillType is invalid.");
            return;
        }
        dly dly2 = (dly)this.xln.remove(n);
        if (dly2 == null) {
            nhv.aav(5, "SFSkillTargetManager", "notifySkillFinished() No targetsession found for skill '" + kps.dww(n) + "' with skilltype=" + n);
            return;
        }
        this.MessageDelegator.aoi(dly2.iye().getGUID());
    }

    public void cbe(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillTargetManager", "notifySkillFoundNoValidTargetObject() SkillType is invalid.");
            return;
        }
        dly dly2 = (dly)this.xln.get(n);
        if (dly2 == null) {
            nhv.aav(5, "SFSkillTargetManager", "notifySkillFoundNoValidTargetObject() No targetsession found for skill '" + kps.dww(n) + "' with skilltype=" + n);
            assert (false);
            return;
        }
        if (dly2.iyl() != null) {
            dlz[] dlzArray = dly2.iyl();
            int n2 = dlzArray.length;
            for (int i = 0; i < n2; ++i) {
                dlzArray[i].cfc();
            }
        }
    }

    public void aaa(int n, dog dog2) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillTargetManager", "notifySkillFoundValidTargetObject() SkillType is invalid.");
            return;
        }
        if (dog2 == null) {
            nhv.aav(5, "SFSkillTargetManager", "notifySkillFoundValidTargetObject() TargetObjectInfo is null.");
            return;
        }
        dly dly2 = (dly)this.xln.get(n);
        if (dly2 == null) {
            nhv.aav(5, "SFSkillTargetManager", "notifySkillFoundValidTargetObject() No targetsession found for skill '" + kps.dww(n) + "' with skilltype=" + n);
            assert (false);
            return;
        }
        if (dly2.iyl() != null) {
            dlz[] dlzArray = dly2.iyl();
            int n2 = dlzArray.length;
            for (int i = 0; i < n2; ++i) {
                dlzArray[i].aaa(dog2);
            }
        }
    }

    public void cbf(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFSkillTargetManager", "stopTargetSessionForSkill() SkillType is invalid.");
            return;
        }
        dly dly2 = (dly)this.xln.remove(n);
        if (dly2 != null) {
            this.MessageDelegator.aoi(dly2.iye().getGUID());
        }
    }
}

