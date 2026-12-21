// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class doz
extends cgf {
    private Map yit = ner.rzk();
    private static Map yii = SFGamelogicInfo.scc();
    private Map yiu = new HashMap();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13057: {
                this.aab((gsk)sFMessageBase);
                break;
            }
            case 13058: {
                this.aaa((gsm)sFMessageBase);
                break;
            }
            case 12813: {
                this.aad((erz)sFMessageBase);
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private SFSpecialEffectConfig aaa(dpb dpb2, gsk gsk2) {
        assert (dpb2 != null);
        assert (gsk2 != null);
        SFSpecialEffectConfig sFSpecialEffectConfig = new SFSpecialEffectConfig();
        sFSpecialEffectConfig.SpecialEffectType = dpb2.SpecialEffectType;
        sFSpecialEffectConfig.Duration = dpb2.Duration;
        if (dpb2.MainEffect) {
            if (gsk2.getTargetObjectGUID() != null) {
                return null;
            }
            sFSpecialEffectConfig.TargetObjectGUID = this.MessageDelegator.kbu();
        } else {
            if (gsk2.getTargetObjectGUID() == null) {
                return null;
            }
            sFSpecialEffectConfig.TargetObjectGUID = gsk2.getTargetObjectGUID();
            sFSpecialEffectConfig.targetObjectPvpFlag = gsk2.targetObjectPvpFlag;
        }
        if (gsk2.fuw() == null) {
            return null;
        }
        sFSpecialEffectConfig.CauseObjectLawful = gsk2.CauseObjectLawful;
        sFSpecialEffectConfig.CauseObjectAlignmentSuspicious = gsk2.CauseObjectAlignmentSuspicious;
        sFSpecialEffectConfig.CauseObjectRaceAlliance = gsk2.CauseObjectRaceAlliance;
        sFSpecialEffectConfig.CauseObjectDuelData = gsk2.CauseObjectDuelData;
        sFSpecialEffectConfig.TargetPosition = gsk2.fuw();
        sFSpecialEffectConfig.StartTime = this.MessageDelegator.fcs().TotalTime;
        sFSpecialEffectConfig.InstrumentId = gsk2.InstrumentId;
        sFSpecialEffectConfig.NoteIndex = gsk2.NoteIndex;
        if (gsk2.lni() > 0) {
            int n;
            sFSpecialEffectConfig.ConfigType = n = gsk2.lni();
            if ((n & 1) > 0) {
                if (gsk2.getSourceObjectGUID() == null) {
                    return null;
                }
                sFSpecialEffectConfig.SourceObjectGUID = gsk2.getSourceObjectGUID();
            }
            if ((n & 2) > 0) {
                if (gsk2.fuv() == null) {
                    return null;
                }
                sFSpecialEffectConfig.SourcePosition = gsk2.fuv();
            }
            if ((n & 4) > 0) {
                if (gsk2.getSourceRotation() == null) {
                    return null;
                }
                sFSpecialEffectConfig.SourceRotation = new nir(gsk2.getSourceRotation());
            }
            if ((n & 8) > 0) {
                if (gsk2.getDuration() <= 0.0 && gsk2.getDuration() != -2.0) {
                    return null;
                }
                sFSpecialEffectConfig.Duration = gsk2.getDuration();
            }
            if ((n & 0x10) > 0) {
                if (gsk2.ghz() <= 0.0f || gsk2.ghz() > 1.0f) {
                    return null;
                }
                if (gsk2.getPowerRadius() < 0.0f || gsk2.getPowerRadius() > 30.0f) {
                    return null;
                }
                sFSpecialEffectConfig.Power = gsk2.ghz();
                sFSpecialEffectConfig.PowerRadius = gsk2.getPowerRadius();
            }
            if ((n & 0x40) > 0) {
                if (gsk2.getPowerRadius() < 0.0f || gsk2.getPowerRadius() > 30.0f) {
                    return null;
                }
                sFSpecialEffectConfig.PowerRadius = gsk2.getPowerRadius();
            }
            if ((n & 0x20) > 0) {
                sFSpecialEffectConfig.TargetObjectExistsInEngineOnly = true;
            }
        }
        return sFSpecialEffectConfig;
    }

    private void aab(gsk gsk2) {
        dpb dpb2 = (dpb)yii.get(gsk2.SpecialEffectType);
        if (dpb2 == null) {
            return;
        }
        if (SFResourceConstants.buq(gsk2.TargetResourceType) && gsk2.TargetObjectGUID != null) {
            SFGUID sFGUID = net.bmt(gsk2.TargetObjectGUID);
            this.yiu.put(sFGUID, gsk2);
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID);
            this.MessageDelegator.abd(ery2);
            return;
        }
        this.aaa(gsk2);
    }

    private void aad(erz erz2) {
        gsk gsk2 = (gsk)this.yiu.get(erz2.aej());
        if (gsk2 != null) {
            gsk2.targetObjectPvpFlag = erz2.ayu();
            this.aaa(gsk2);
        }
    }

    private void aaa(gsk gsk2) {
        boolean bl;
        dpb dpb2 = (dpb)yii.get(gsk2.SpecialEffectType);
        if (dpb2 == null) {
            return;
        }
        SFSpecialEffectConfig sFSpecialEffectConfig = this.aaa(dpb2, gsk2);
        if (sFSpecialEffectConfig == null) {
            return;
        }
        SFGUID sFGUID = null;
        if (gsk2.hjp != null) {
            if (!gsk2.hjp.equalsObjectSpace(this.GUID)) {
                return;
            }
            sFGUID = gsk2.hjp;
        } else {
            sFGUID = this.MessageDelegator.kbu();
        }
        if (gsk2.lnj() != null) {
            sFSpecialEffectConfig.IgnoreSubscriberGUID = gsk2.lnj();
        }
        boolean bl2 = bl = sFSpecialEffectConfig.Duration == -2.0;
        if (bl) {
            Cloneable cloneable;
            dpb dpb3 = dpb2.jdp();
            dpb3.GUID = sFGUID;
            dpb3.gys = sFSpecialEffectConfig;
            this.yit.put(dpb3.GUID, dpb3);
            if (sFSpecialEffectConfig.TargetObjectExistsInEngineOnly) {
                cloneable = net.acu(net.boyy, 65534);
                gsd gsd2 = (gsd)this.MessageDelegator.aap(13063, this.GUID, (SFGUID)cloneable);
                gsd2.hjp = sFGUID;
                gsd2.ajth = sFSpecialEffectConfig;
                this.MessageDelegator.abd(gsd2);
                gsd2 = (gsd)this.MessageDelegator.aap(13063, this.GUID, net.boyy);
                gsd2.hjp = sFGUID;
                gsd2.ajth = sFSpecialEffectConfig;
                this.MessageDelegator.abd(gsd2);
            } else {
                cloneable = net.acu(net.boyy, sFSpecialEffectConfig.TargetObjectGUID.getNodeID());
                gsd gsd3 = (gsd)this.MessageDelegator.aap(13063, this.GUID, (SFGUID)cloneable);
                gsd3.hjp = sFGUID;
                gsd3.ajth = sFSpecialEffectConfig;
                this.MessageDelegator.abd(gsd3);
            }
            if (gsk2.lnh()) {
                cloneable = (gse)this.MessageDelegator.aap(13059, this.GUID, gsk2.aej());
                this.MessageDelegator.aab(gsk2, (SFMessageBase)cloneable);
                ((gse)cloneable).hjp = dpb3.GUID;
                if (dpb3.MainEffect) {
                    ((gse)cloneable).MainObjectGUID = dpb3.gys.TargetObjectGUID;
                }
                this.MessageDelegator.abd((SFMessageBase)cloneable);
            }
        } else if (sFSpecialEffectConfig.TargetObjectExistsInEngineOnly || this.GUID.equalsObjectSpace(sFSpecialEffectConfig.TargetObjectGUID)) {
            SFGUID sFGUID2 = net.acu(net.bozm, 65534);
            gsi gsi2 = (gsi)this.MessageDelegator.aap(13060, this.GUID, sFGUID2);
            gsi2.hjp = sFGUID;
            gsi2.ajth = sFSpecialEffectConfig;
            this.MessageDelegator.abd(gsi2);
            gsi2 = (gsi)this.MessageDelegator.aap(13060, this.GUID, net.bozm);
            gsi2.hjp = sFGUID;
            gsi2.ajth = sFSpecialEffectConfig;
            this.MessageDelegator.abd(gsi2);
            this.MessageDelegator.bel(sFGUID);
        } else {
            if (sFSpecialEffectConfig.TargetObjectGUID != null) {
                SFGUID sFGUID3 = net.acu(net.boyz, sFSpecialEffectConfig.TargetObjectGUID.getNodeID());
                gsj gsj2 = (gsj)this.MessageDelegator.aap(13061, this.GUID, sFGUID3);
                gsj2.hjp = sFGUID;
                gsj2.ajth = sFSpecialEffectConfig;
                this.MessageDelegator.abd(gsj2);
            }
            this.MessageDelegator.bel(sFGUID);
        }
    }

    private void aaa(gsm gsm2) {
        switch (gsm2.ajtn) {
            case 1: {
                this.bbj(gsm2.hjp);
                break;
            }
            case 2: {
                for (dpb dpb2 : this.yit.values()) {
                    this.MessageDelegator.aoi(dpb2.GUID);
                }
                this.yit.clear();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void bbj(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        dpb dpb2 = (dpb)this.yit.remove(sFGUID);
        if (dpb2 == null) {
            return;
        }
        if (dpb2.gys.TargetObjectExistsInEngineOnly) {
            SFGUID sFGUID2 = net.acu(net.boyy, 65534);
            gsh gsh2 = (gsh)this.MessageDelegator.aap(13064, this.GUID, sFGUID2);
            gsh2.hjp = sFGUID;
            this.MessageDelegator.abd(gsh2);
            gsh2 = (gsh)this.MessageDelegator.aap(13064, this.GUID, net.boyy);
            gsh2.hjp = sFGUID;
            this.MessageDelegator.abd(gsh2);
        } else {
            SFGUID sFGUID3 = net.acu(net.boyy, dpb2.gys.TargetObjectGUID.getNodeID());
            gsh gsh3 = (gsh)this.MessageDelegator.aap(13064, this.GUID, sFGUID3);
            gsh3.hjp = sFGUID;
            this.MessageDelegator.abd(gsh3);
        }
    }
}

