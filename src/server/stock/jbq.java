// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jbq
extends cdd {
    private kgq juy = null;
    private Map juz = null;

    public jbq() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.FLAME_THROWER;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c(5, "SFFlameThrowerFO", "doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9230) {
            dkh.c(5, "SFFlameThrowerFO", "doFunction() FunctionMessage is not a SFFunctionFlameThrowerEffectMessage.");
            dkh.c(5, "SFFlameThrowerFO", "doFunction() FromGUID=" + ayz2.cC() + " Message is: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.juy = (kgq)ayz2;
        this.Active = false;
        if (this.juy.Duration <= 0.0) {
            dkh.c(5, "SFFlameThrowerFO", "doFunction() Duration is invalid.");
            this.aAC();
            return;
        }
        this.SN();
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4866: {
                this.handleLineContainmentResponse((bpi)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected final void a(lfc lfc2) {
        assert (lfc2 != null);
        wi wi2 = (wi)this.juz.get(lfc2.bp);
        if (wi2 != null) {
            return;
        }
        wi2 = new wi(this, null);
        wi2.bp = lfc2.bp;
        wi2.Vn = this.aye + this.juy.EffectDuration;
        this.juz.put(wi2.bp, wi2);
        this.kv(lfc2.bp);
    }

    @Override
    protected final void a(lfc lfc2, Iterator iterator) {
        assert (lfc2 != null);
        if (iterator != null) {
            iterator.remove();
        }
    }

    @Override
    protected final void abT() {
        this.dzb = false;
    }

    private int a(float[] fArray, SFGUID[] sFGUIDArray, SFGUID[] sFGUIDArray2) {
        assert (fArray != null);
        assert (fArray.length > 0);
        int n2 = -1;
        float f2 = 100000.0f;
        int n3 = fArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!(fArray[i2] < f2) || this.P(sFGUIDArray[i2], sFGUIDArray2[i2])) continue;
            n2 = i2;
            f2 = fArray[i2];
        }
        if (n2 >= 0) {
            // empty if block
        }
        return n2;
    }

    private void handleLineContainmentResponse(bpi bpi2) {
        if (bpi2.gJ() == null) {
            dkh.c(5, "SFFlameThrowerFO", "handleLineContainmentResponse() RequestGUID is null.");
            return;
        }
        if (bpi2.cKp == null) {
            dkh.c(5, "SFFlameThrowerFO", "handleLineContainmentResponse() ObjectGUIDs array is null.");
            return;
        }
        if (bpi2.cKq == null) {
            dkh.c(5, "SFFlameThrowerFO", "handleLineContainmentResponse() OwnerObjectGUIDs array is null.");
            return;
        }
        if (bpi2.cKr == null) {
            dkh.c(5, "SFFlameThrowerFO", "handleLineContainmentResponse() Distances array is null.");
            return;
        }
        if (bpi2.cKs == null) {
            dkh.c(5, "SFFlameThrowerFO", "handleLineContainmentResponse() Positions array is null.");
            return;
        }
        if (bpi2.ResourceTypes == null) {
            dkh.c(5, "SFFlameThrowerFO", "handleLineContainmentResponse() ResourceTypes array is null.");
            return;
        }
        if (bpi2.cKu == null) {
            dkh.c(5, "SFFlameThrowerFO", "handleLineContainmentResponse() HitLocations array is null.");
            return;
        }
        SFGUID[] sFGUIDArray = bpi2.cKp;
        SFGUID[] sFGUIDArray2 = bpi2.cKq;
        float[] fArray = bpi2.cKr;
        SFVector3[] sFVector3Array = bpi2.cKs;
        int[] nArray = bpi2.ResourceTypes;
        int[] nArray2 = bpi2.cKu;
        assert (sFGUIDArray2 != null);
        assert (nArray != null);
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (sFGUIDArray.length == nArray.length);
        assert (sFGUIDArray.length == sFVector3Array.length);
        assert (sFGUIDArray.length == nArray2.length);
        int n2 = -1;
        if (sFGUIDArray.length <= 0 || fArray.length <= 0 || (n2 = this.a(fArray, sFGUIDArray, sFGUIDArray2)) < 0) {
            // empty if block
        }
        SFVector3 sFVector3 = null;
        if (n2 >= 0) {
            sFVector3 = sFVector3Array[n2];
            if (this.juy.cwL > 0) {
                this.b(this.juy.cwL, this.juy.dYj, sFVector3);
            }
        } else {
            sFVector3 = new SFVector3(this.juy.Direction);
            sFVector3.multiply(this.juy.eS);
            sFVector3.add(this.juy.Position);
            if (this.juy.cwL > 0) {
                this.b(this.juy.cwL, this.juy.dYj, sFVector3);
            }
        }
        this.aye = this.MessageDelegator.yx().TotalTime;
        this.setRadius(this.juy.Radius);
        this.ag(sFVector3);
        this.eq(null);
        this.o(this.juy.cOv);
        this.T(this.aye + this.juy.Duration);
        this.Active = true;
        this.juz = kvs.cgz();
        this.abR();
    }

    private void kv(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes = SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT;
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = this.juy.krc;
        gsx2.SourceObjectGUID = this.juy.SourceObjectGUID;
        gsx2.TargetObjectGUID = sFGUID;
        gsx2.IW = this.juy.IW;
        gsx2.NG = this.juy.NG;
        gsx2.IY = this.juy.IY;
        gsx2.IZ = this.juy.IZ;
        gsx2.Magnitude = this.juy.Magnitude;
        gsx2.Duration = this.juy.Duration;
        gsx2.hFe = this.juy.hFe;
        gsx2.a(sFSkillConstants$HitLocationTypes);
        gsx2.hQ = this.juy.hQ;
        gsx2.EffectType = this.juy.EffectType;
        gsx2.dva = this.juy.dva;
        gsx2.dvb = this.juy.dvb;
        gsx2.EffectDuration = this.juy.EffectDuration;
        gsx2.hFg = this.juy.hFg;
        gsx2.Ja = this.juy.Ja;
        gsx2.SourcePosition = this.juy.SourcePosition;
        this.MessageDelegator.x(gsx2);
        if (this.juy.dYi <= 0) {
            return;
        }
        gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.bt = this.juy.krc;
        gsx2.SourceObjectGUID = this.juy.SourceObjectGUID;
        gsx2.TargetObjectGUID = sFGUID;
        gsx2.IW = this.juy.IW;
        gsx2.NG = this.juy.NG;
        gsx2.IY = this.juy.IY;
        gsx2.IZ = this.juy.IZ;
        gsx2.Magnitude = this.juy.Magnitude;
        gsx2.Duration = this.juy.Duration;
        gsx2.hFe = this.juy.hFe;
        gsx2.a(sFSkillConstants$HitLocationTypes);
        gsx2.hQ = this.juy.hQ;
        gsx2.EffectType = this.juy.dYi;
        gsx2.dva = this.juy.dva;
        gsx2.dvb = this.juy.dvb;
        gsx2.EffectDuration = this.juy.EffectDuration;
        gsx2.hFg = this.juy.hFg;
        gsx2.Ja = this.juy.Ja;
        gsx2.SourcePosition = this.juy.SourcePosition;
        this.MessageDelegator.x(gsx2);
    }

    private void SN() {
        assert (this.juy != null);
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(2);
        dho2.nS(2);
        dho2.r(this.juy.Position);
        dho2.Y(this.juy.Direction);
        dho2.setLength(this.juy.eS);
        this.MessageDelegator.a(dho2);
    }

    private void b(int n2, SFGUID sFGUID, SFVector3 sFVector3) {
        assert (n2 > 0);
        assert (sFVector3 != null);
        assert (this.juy.dYj != null);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZc);
        gmp2.setSpecialEffectType(n2);
        gmp2.setStartTime(0.0);
        gmp2.kt(true);
        gmp2.setTargetObjectGUID(sFGUID);
        gmp2.setTargetPosition(new SFVector3(sFVector3));
        int n3 = 1;
        gmp2.setSourceObjectGUID(this.juy.dYj);
        gmp2.setSourcePosition(this.juy.SourcePosition);
        gmp2.wC(n3 |= 2);
        this.MessageDelegator.w(gmp2);
    }

    private boolean P(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (sFGUID2.equals(bvd.cVR)) {
            return false;
        }
        if (sFGUID2.equals(this.juy.dYj)) {
            return true;
        }
        return hip.bqA() && sFGUID2.getNodeID() != 3;
    }
}

