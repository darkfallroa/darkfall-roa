// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bap
extends epa {
    private boolean V = true;
    private jic bsP = null;
    private SFGUID IU = null;

    public bap() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.AREA_INSTANT_EFFECT;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c(5, "SFAreaInstantEffectFO", "doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9224) {
            dkh.c(5, "SFAreaInstantEffectFO", "doFunction() FunctionMessage is not a SFFunctionAreaEffectMessage.");
            dkh.c(5, "SFAreaInstantEffectFO", "doFunction() FromGUID=" + ayz2.cC() + " Message is: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.bsP = (jic)ayz2;
        if (this.bsP.IU != null) {
            this.IU = this.bsP.IU;
        }
        this.HD();
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4867: {
                this.a((gtz)sFResponseBase);
                this.aAC();
                break;
            }
            default: {
                dkh.c(5, "SFAreaInstantEffectFO", "receiveResponse() Unhandled response received: " + sFResponseBase.getClass().getName());
                return;
            }
        }
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, int n2, SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes, boolean bl2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFVector3 != null);
        assert (sFSkillConstants$HitLocationTypes != null);
        if (this.a(sFGUID2, n2, this.bsP.cOv)) {
            return;
        }
        if (bl2 && sFSkillConstants$HitLocationTypes == SFSkillConstants$HitLocationTypes.HIT_IN_THE_BACK) {
            sFSkillConstants$HitLocationTypes = SFSkillConstants$HitLocationTypes.NO_HIT;
        }
        this.a(sFGUID2, sFVector3, n2, sFSkillConstants$HitLocationTypes);
    }

    private void a(gtz gtz2) {
        SFGUID[] sFGUIDArray = gtz2.cKp;
        SFGUID[] sFGUIDArray2 = gtz2.cKq;
        int[] nArray = gtz2.ResourceTypes;
        SFVector3[] sFVector3Array = gtz2.cKs;
        int[] nArray2 = gtz2.cKu;
        boolean bl2 = Xl.isDescendant(this.bsP.IY, arc.aSL);
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            if (this.IU != null) {
                this.a(this.IU, this.IU, this.bsP.Position, this.bsP.TargetResourceType, this.bsP.bjk(), false);
            }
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
            if (this.IU != null && this.IU.equals(sFGUIDArray2[i2])) {
                this.a(this.IU, this.IU, this.bsP.Position, this.bsP.TargetResourceType, this.bsP.bjk(), false);
                this.IU = null;
                continue;
            }
            SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes = SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(nArray2[i2]);
            this.a(sFGUIDArray[i2], sFGUIDArray2[i2], sFVector3Array[i2], nArray[i2], sFSkillConstants$HitLocationTypes, bl2);
        }
        if (this.IU != null) {
            this.a(this.IU, this.IU, this.bsP.Position, this.bsP.TargetResourceType, this.bsP.bjk(), false);
        }
    }

    private void a(SFGUID sFGUID, SFVector3 sFVector3, int n2, SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes) {
        assert (sFGUID != null);
        assert (sFSkillConstants$HitLocationTypes != null);
        float f2 = SFVector3.distance(this.bsP.Position, sFVector3);
        if (this.bsP.jAP) {
            // empty if block
        }
        float f3 = 1.0f;
        if (!this.bsP.jAP && f2 > this.bsP.Radius * 0.3f) {
            f3 = izc.r(1.0f - f2 / (this.bsP.Radius * 1.725f), 0.25f, 1.0f);
        }
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = this.bsP.cOw;
        gsx2.SourceObjectGUID = this.bsP.SourceObjectGUID;
        gsx2.TargetObjectGUID = sFGUID;
        gsx2.IW = this.bsP.IW;
        gsx2.NG = this.bsP.NG;
        gsx2.IY = this.bsP.IY;
        gsx2.IZ = this.bsP.IZ;
        gsx2.Magnitude = this.bsP.Magnitude * f3;
        gsx2.Duration = this.bsP.Duration;
        gsx2.hFe = this.bsP.hFe;
        gsx2.a(sFSkillConstants$HitLocationTypes);
        gsx2.hQ = this.bsP.hQ;
        gsx2.EffectType = this.bsP.EffectType;
        gsx2.dva = this.bsP.dva;
        gsx2.dvb = this.bsP.dvb;
        gsx2.EffectDuration = this.bsP.EffectDuration;
        gsx2.hFg = this.bsP.hFg;
        gsx2.Ja = this.bsP.Ja;
        gsx2.SourcePosition = this.bsP.SourcePosition;
        this.MessageDelegator.x(gsx2);
        if (this.bsP.hFe > 0.0f && lft.Jb(n2)) {
            gfx gfx2 = (gfx)this.MessageDelegator.a(4621, this.GUID, bvd.cXy);
            gfx2.Center = this.bsP.Position;
            gfx2.gQ = sFGUID;
            gfx2.ecX = sFVector3;
            gfx2.cCz = this.bsP.hFe;
            gfx2.Radius = this.bsP.Radius;
            this.MessageDelegator.w(gfx2);
        }
        if (this.bsP.dYi <= 0) {
            return;
        }
        gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = this.bsP.cOw;
        gsx2.SourceObjectGUID = this.bsP.SourceObjectGUID;
        gsx2.TargetObjectGUID = sFGUID;
        gsx2.IW = this.bsP.IW;
        gsx2.NG = this.bsP.NG;
        gsx2.IY = this.bsP.IY;
        gsx2.IZ = this.bsP.IZ;
        gsx2.Magnitude = this.bsP.Magnitude * f3;
        gsx2.Duration = this.bsP.Duration;
        gsx2.hFe = this.bsP.hFe;
        gsx2.a(sFSkillConstants$HitLocationTypes);
        gsx2.hQ = this.bsP.hQ;
        gsx2.EffectType = this.bsP.dYi;
        gsx2.dva = this.bsP.dva;
        gsx2.dvb = this.bsP.dvb;
        gsx2.EffectDuration = this.bsP.EffectDuration;
        gsx2.hFg = this.bsP.hFg;
        gsx2.Ja = this.bsP.Ja;
        gsx2.SourcePosition = this.bsP.SourcePosition;
        this.MessageDelegator.x(gsx2);
    }

    private void HD() {
        assert (this.bsP != null);
        czo czo2 = (czo)this.MessageDelegator.ef(2819);
        czo2.ada = this.GUID;
        czo2.awP = false;
        czo2.hdj = 0;
        czo2.eiH = this.bsP.Position;
        czo2.SphereRadius = this.bsP.Radius;
        czo2.dzf = this.bsP.dzf;
        czo2.eiI = 10;
        czo2.eiJ = false;
        czo2.ObjectType = 0;
        if (this.bsP.IT != null) {
            czo2.eiK = new SFGUID[]{this.bsP.IT};
        }
        this.MessageDelegator.a(czo2);
    }
}

