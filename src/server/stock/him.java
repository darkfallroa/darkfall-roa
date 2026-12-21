// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class him
extends epa {
    public him() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.GUARD_TOWER;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9231) {
            this.aAC();
            return;
        }
        crw crw2 = (crw)ayz2;
        boolean bl2 = true;
        if (crw2.EffectType <= 0) {
            bl2 = false;
        } else if (crw2.SpecialEffectType <= 0) {
            bl2 = false;
        } else if (crw2.Magnitude == 0.0f) {
            bl2 = false;
        } else if (crw2.dYj == null) {
            bl2 = false;
        } else if (crw2.SourcePosition == null) {
            bl2 = false;
        } else if (crw2.dYk == null) {
            bl2 = false;
        }
        if (!bl2) {
            this.aAC();
            return;
        }
        SFGUID[] sFGUIDArray = crw2.dYk;
        int n3 = sFGUIDArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (sFGUIDArray[i2] == null) continue;
            this.b(sFGUIDArray[i2], crw2);
            this.a(sFGUIDArray[i2], crw2);
        }
        this.aAC();
    }

    private void a(SFGUID sFGUID, crw crw2) {
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = lmr.lnF;
        gsx2.SourceObjectGUID = crw2.SourceObjectGUID;
        gsx2.TargetObjectGUID = sFGUID;
        gsx2.IW = crw2.IW;
        gsx2.NG = crw2.NG;
        gsx2.IY = crw2.IY;
        gsx2.IZ = 0.0f;
        gsx2.Magnitude = crw2.Magnitude;
        gsx2.Duration = 0.0;
        gsx2.hFe = 0.0f;
        gsx2.a(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
        gsx2.hQ = 1;
        gsx2.EffectType = crw2.EffectType;
        gsx2.dva = 0;
        gsx2.dvb = 1;
        gsx2.EffectDuration = -3.0;
        gsx2.SourcePosition = crw2.SourcePosition;
        this.MessageDelegator.x(gsx2);
        if (crw2.dYi <= 0) {
            return;
        }
        gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = lmr.lnF;
        gsx2.SourceObjectGUID = crw2.SourceObjectGUID;
        gsx2.TargetObjectGUID = sFGUID;
        gsx2.IW = crw2.IW;
        gsx2.NG = crw2.NG;
        gsx2.IY = crw2.IY;
        gsx2.IZ = 0.0f;
        gsx2.Magnitude = crw2.Magnitude;
        gsx2.Duration = 0.0;
        gsx2.hFe = 0.0f;
        gsx2.a(SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT);
        gsx2.hQ = 1;
        gsx2.EffectType = crw2.dYi;
        gsx2.dva = 0;
        gsx2.dvb = 1;
        gsx2.EffectDuration = -3.0;
        gsx2.SourcePosition = crw2.SourcePosition;
        this.MessageDelegator.x(gsx2);
    }

    private void b(SFGUID sFGUID, crw crw2) {
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZc);
        gmp2.setSpecialEffectType(crw2.SpecialEffectType);
        SFVector3 sFVector3 = new SFVector3(crw2.SourcePosition);
        sFVector3.y -= 10.0f;
        gmp2.setTargetPosition(sFVector3);
        gmp2.setStartTime(0.0);
        gmp2.kt(true);
        gmp2.fL(null);
        gmp2.setTargetObjectGUID(sFGUID);
        gmp2.wC(2);
        gmp2.setSourcePosition(crw2.SourcePosition);
        this.MessageDelegator.w(gmp2);
    }
}

