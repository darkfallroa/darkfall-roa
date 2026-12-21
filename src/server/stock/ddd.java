// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ddd
extends esw {
    private Map eoH = kvs.cgz();
    private static Map alw = hsj.bvO();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13057: {
                this.a((gmp)sFMessageBase);
                break;
            }
            case 13058: {
                this.a((cvu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private SFSpecialEffectConfig a(efh efh2, gmp gmp2) {
        assert (efh2 != null);
        assert (gmp2 != null);
        SFSpecialEffectConfig sFSpecialEffectConfig = new SFSpecialEffectConfig();
        sFSpecialEffectConfig.SpecialEffectType = efh2.SpecialEffectType;
        sFSpecialEffectConfig.Duration = efh2.Duration;
        if (efh2.MainEffect) {
            if (gmp2.getTargetObjectGUID() != null) {
                return null;
            }
            sFSpecialEffectConfig.TargetObjectGUID = this.MessageDelegator.DT();
        } else {
            if (gmp2.getTargetObjectGUID() == null) {
                return null;
            }
            sFSpecialEffectConfig.TargetObjectGUID = gmp2.getTargetObjectGUID();
        }
        if (gmp2.getTargetPosition() == null) {
            return null;
        }
        sFSpecialEffectConfig.TargetPosition = gmp2.getTargetPosition();
        sFSpecialEffectConfig.StartTime = this.MessageDelegator.yx().TotalTime;
        if (gmp2.bfQ() > 0) {
            int n2;
            sFSpecialEffectConfig.ConfigType = n2 = gmp2.bfQ();
            if ((n2 & 1) > 0) {
                if (gmp2.getSourceObjectGUID() == null) {
                    return null;
                }
                sFSpecialEffectConfig.SourceObjectGUID = gmp2.getSourceObjectGUID();
            }
            if ((n2 & 2) > 0) {
                if (gmp2.getSourcePosition() == null) {
                    return null;
                }
                sFSpecialEffectConfig.SourcePosition = gmp2.getSourcePosition();
            }
            if ((n2 & 4) > 0) {
                if (gmp2.getSourceRotation() == null) {
                    return null;
                }
                sFSpecialEffectConfig.SourceRotation = new jei(gmp2.getSourceRotation());
            }
            if ((n2 & 8) > 0) {
                if (gmp2.getDuration() <= 0.0 && gmp2.getDuration() != -2.0) {
                    return null;
                }
                sFSpecialEffectConfig.Duration = gmp2.getDuration();
            }
            if ((n2 & 0x10) > 0) {
                if (gmp2.getPower() <= 0.0f || gmp2.getPower() > 1.0f) {
                    return null;
                }
                if (gmp2.getPowerRadius() < 0.0f || gmp2.getPowerRadius() > 30.0f) {
                    return null;
                }
                sFSpecialEffectConfig.Power = gmp2.getPower();
                sFSpecialEffectConfig.PowerRadius = gmp2.getPowerRadius();
            }
            if ((n2 & 0x20) > 0) {
                sFSpecialEffectConfig.TargetObjectExistsInEngineOnly = true;
            }
        }
        return sFSpecialEffectConfig;
    }

    private void a(gmp gmp2) {
        boolean bl2;
        efh efh2 = (efh)alw.get(gmp2.SpecialEffectType);
        if (efh2 == null) {
            return;
        }
        SFSpecialEffectConfig sFSpecialEffectConfig = this.a(efh2, gmp2);
        if (sFSpecialEffectConfig == null) {
            return;
        }
        SFGUID sFGUID = null;
        if (gmp2.kl != null) {
            if (!gmp2.kl.equalsObjectSpace(this.GUID)) {
                return;
            }
            sFGUID = gmp2.kl;
        } else {
            sFGUID = this.MessageDelegator.DT();
        }
        if (gmp2.bfR() != null) {
            sFSpecialEffectConfig.IgnoreSubscriberGUID = gmp2.bfR();
        }
        boolean bl3 = bl2 = sFSpecialEffectConfig.Duration == -2.0;
        if (bl2) {
            Cloneable cloneable;
            efh efh3 = efh2.aBG();
            efh3.GUID = sFGUID;
            efh3.fio = sFSpecialEffectConfig;
            this.eoH.put(efh3.GUID, efh3);
            if (sFSpecialEffectConfig.TargetObjectExistsInEngineOnly) {
                cloneable = bvd.i(bvd.cVY, 65534);
                cjj cjj2 = (cjj)this.MessageDelegator.a(13063, this.GUID, (SFGUID)cloneable);
                cjj2.kl = sFGUID;
                cjj2.dxf = sFSpecialEffectConfig;
                this.MessageDelegator.w(cjj2);
                cjj2 = (cjj)this.MessageDelegator.a(13063, this.GUID, bvd.cVY);
                cjj2.kl = sFGUID;
                cjj2.dxf = sFSpecialEffectConfig;
                this.MessageDelegator.w(cjj2);
            } else {
                cloneable = bvd.i(bvd.cVY, sFSpecialEffectConfig.TargetObjectGUID.getNodeID());
                cjj cjj3 = (cjj)this.MessageDelegator.a(13063, this.GUID, (SFGUID)cloneable);
                cjj3.kl = sFGUID;
                cjj3.dxf = sFSpecialEffectConfig;
                this.MessageDelegator.w(cjj3);
            }
            if (gmp2.bfP()) {
                cloneable = (ecw)this.MessageDelegator.a(13059, this.GUID, gmp2.cC());
                this.MessageDelegator.a(gmp2, (SFMessageBase)cloneable);
                ((ecw)cloneable).kl = efh3.GUID;
                if (efh3.MainEffect) {
                    ((ecw)cloneable).MainObjectGUID = efh3.fio.TargetObjectGUID;
                }
                this.MessageDelegator.w((SFMessageBase)cloneable);
            }
        } else if (sFSpecialEffectConfig.TargetObjectExistsInEngineOnly || this.GUID.equalsObjectSpace(sFSpecialEffectConfig.TargetObjectGUID)) {
            SFGUID sFGUID2 = bvd.i(bvd.cWl, 65534);
            glw glw2 = (glw)this.MessageDelegator.a(13060, this.GUID, sFGUID2);
            glw2.kl = sFGUID;
            glw2.dxf = sFSpecialEffectConfig;
            this.MessageDelegator.w(glw2);
            glw2 = (glw)this.MessageDelegator.a(13060, this.GUID, bvd.cWl);
            glw2.kl = sFGUID;
            glw2.dxf = sFSpecialEffectConfig;
            this.MessageDelegator.w(glw2);
            this.MessageDelegator.gA(sFGUID);
        } else {
            if (sFSpecialEffectConfig.TargetObjectGUID != null) {
                SFGUID sFGUID3 = bvd.i(bvd.cVZ, sFSpecialEffectConfig.TargetObjectGUID.getNodeID());
                leh leh2 = (leh)this.MessageDelegator.a(13061, this.GUID, sFGUID3);
                leh2.kl = sFGUID;
                leh2.dxf = sFSpecialEffectConfig;
                this.MessageDelegator.w(leh2);
            }
            this.MessageDelegator.gA(sFGUID);
        }
    }

    private void a(cvu cvu2) {
        switch (cvu2.eer) {
            case 1: {
                this.fi(cvu2.kl);
                break;
            }
            case 2: {
                for (efh efh2 : this.eoH.values()) {
                    this.MessageDelegator.bv(efh2.GUID);
                }
                this.eoH.clear();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void fi(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        efh efh2 = (efh)this.eoH.remove(sFGUID);
        if (efh2 == null) {
            return;
        }
        if (efh2.fio.TargetObjectExistsInEngineOnly) {
            SFGUID sFGUID2 = bvd.i(bvd.cVY, 65534);
            lqr lqr2 = (lqr)this.MessageDelegator.a(13064, this.GUID, sFGUID2);
            lqr2.kl = sFGUID;
            this.MessageDelegator.w(lqr2);
            lqr2 = (lqr)this.MessageDelegator.a(13064, this.GUID, bvd.cVY);
            lqr2.kl = sFGUID;
            this.MessageDelegator.w(lqr2);
        } else {
            SFGUID sFGUID3 = bvd.i(bvd.cVY, efh2.fio.TargetObjectGUID.getNodeID());
            lqr lqr3 = (lqr)this.MessageDelegator.a(13064, this.GUID, sFGUID3);
            lqr3.kl = sFGUID;
            this.MessageDelegator.w(lqr3);
        }
    }
}

