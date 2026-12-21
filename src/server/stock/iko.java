// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class iko
extends epa {
    private bsg iUZ = null;

    public iko() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.LINE_INSTANT_EFFECT;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c(5, "SFLineInstantEffectFO", "doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9233) {
            dkh.c(5, "SFLineInstantEffectFO", "doFunction() FunctionMessage is not a SFFunctionLineEffectMessage.");
            dkh.c(5, "SFLineInstantEffectFO", "doFunction() FromGUID=" + ayz2.cC() + " Message is: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.iUZ = (bsg)ayz2;
        this.SN();
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
                this.aAC();
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void handleLineContainmentResponse(bpi bpi2) {
        if (bpi2.gJ() == null) {
            dkh.c(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() RequestGUID is null.");
            return;
        }
        if (bpi2.cKp == null) {
            dkh.c(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() ObjectGUIDs array is null.");
            return;
        }
        if (bpi2.cKq == null) {
            dkh.c(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() OwnerObjectGUIDs array is null.");
            return;
        }
        if (bpi2.cKr == null) {
            dkh.c(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() Distances array is null.");
            return;
        }
        if (bpi2.cKs == null) {
            dkh.c(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() Positions array is null.");
            return;
        }
        if (bpi2.ResourceTypes == null) {
            dkh.c(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() ResourceTypes array is null.");
            return;
        }
        if (bpi2.cKu == null) {
            dkh.c(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() HitLocations array is null.");
            return;
        }
        SFGUID[] sFGUIDArray = bpi2.cKp;
        SFGUID[] sFGUIDArray2 = bpi2.cKq;
        float[] fArray = bpi2.cKr;
        SFVector3[] sFVector3Array = bpi2.cKs;
        int[] nArray = bpi2.ResourceTypes;
        int[] nArray2 = bpi2.cKu;
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            return;
        }
        assert (sFGUIDArray2 != null);
        assert (nArray != null);
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (sFGUIDArray.length == nArray.length);
        assert (sFGUIDArray.length == sFVector3Array.length);
        assert (sFGUIDArray.length == nArray2.length);
        int n2 = sFGUIDArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.a(sFGUIDArray2[i2], nArray[i2], this.iUZ.cOv)) continue;
            this.a(sFGUIDArray2[i2], sFVector3Array[i2], nArray[i2], nArray2[i2]);
        }
    }

    private void a(SFGUID sFGUID, SFVector3 sFVector3, int n2, int n3) {
        assert (sFGUID != null);
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = this.iUZ.cOw;
        gsx2.SourceObjectGUID = this.iUZ.SourceObjectGUID;
        gsx2.TargetObjectGUID = sFGUID;
        gsx2.IW = this.iUZ.IW;
        gsx2.NG = this.iUZ.NG;
        gsx2.IY = this.iUZ.IY;
        gsx2.IZ = this.iUZ.IZ;
        gsx2.Magnitude = this.iUZ.Magnitude;
        gsx2.Duration = this.iUZ.Duration;
        gsx2.hFe = this.iUZ.hFe;
        gsx2.a(SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(n3));
        gsx2.hQ = this.iUZ.hQ;
        gsx2.EffectType = this.iUZ.EffectType;
        gsx2.dva = this.iUZ.dva;
        gsx2.dvb = this.iUZ.dvb;
        gsx2.EffectDuration = this.iUZ.EffectDuration;
        gsx2.hFg = this.iUZ.hFg;
        gsx2.Ja = this.iUZ.Ja;
        gsx2.SourcePosition = this.iUZ.SourcePosition;
        this.MessageDelegator.x(gsx2);
        if (this.iUZ.dYi <= 0) {
            return;
        }
        gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = this.iUZ.cOw;
        gsx2.SourceObjectGUID = this.iUZ.SourceObjectGUID;
        gsx2.TargetObjectGUID = sFGUID;
        gsx2.IW = this.iUZ.IW;
        gsx2.NG = this.iUZ.NG;
        gsx2.IY = this.iUZ.IY;
        gsx2.IZ = this.iUZ.IZ;
        gsx2.Magnitude = this.iUZ.Magnitude;
        gsx2.Duration = this.iUZ.Duration;
        gsx2.hFe = this.iUZ.hFe;
        gsx2.a(SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(n3));
        gsx2.hQ = this.iUZ.hQ;
        gsx2.EffectType = this.iUZ.dYi;
        gsx2.dva = this.iUZ.dva;
        gsx2.dvb = this.iUZ.dvb;
        gsx2.EffectDuration = this.iUZ.EffectDuration;
        gsx2.hFg = this.iUZ.hFg;
        gsx2.Ja = this.iUZ.Ja;
        gsx2.SourcePosition = this.iUZ.SourcePosition;
        this.MessageDelegator.x(gsx2);
    }

    private void SN() {
        assert (this.iUZ != null);
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(2);
        dho2.nS(2);
        dho2.r(this.iUZ.Position);
        dho2.Y(this.iUZ.Direction);
        dho2.setLength(this.iUZ.eS);
        this.MessageDelegator.a(dho2);
    }
}

