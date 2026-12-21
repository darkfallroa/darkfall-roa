// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bwl
extends bwh {
    private fns nli = null;
    private Map njk = null;

    public bwl() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.FLAME_THROWER;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFFlameThrowerFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9230) {
            nhv.aav(5, "SFFlameThrowerFO", "doFunction() FunctionMessage is not a SFFunctionFlameThrowerEffectMessage.");
            nhv.aav(5, "SFFlameThrowerFO", "doFunction() FromGUID=" + String.valueOf(foo2.aej()) + " Message is: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.nli = (fns)foo2;
        this.Active = false;
        if (this.nli.Duration <= 0.0) {
            nhv.aav(5, "SFFlameThrowerFO", "doFunction() Duration is invalid.");
            this.fdb();
            return;
        }
        this.fdm();
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected final void aaa(bwt bwt2) {
        assert (bwt2 != null);
        bwm bwm2 = (bwm)this.njk.get(bwt2.dho);
        if (bwm2 != null) {
            return;
        }
        bwm2 = new bwm(this);
        bwm2.dho = bwt2.dho;
        bwm2.njm = this.icy + this.nli.EffectDuration;
        this.njk.put(bwm2.dho, bwm2);
        this.apz(bwt2.dho);
    }

    @Override
    protected final void aaa(bwt bwt2, Iterator iterator) {
        assert (bwt2 != null);
        if (iterator != null) {
            iterator.remove();
        }
    }

    @Override
    protected final void fdc() {
        this.njo = false;
    }

    private int aaa(float[] fArray, SFGUID[] sFGUIDArray, SFGUID[] sFGUIDArray2) {
        assert (fArray != null);
        assert (fArray.length > 0);
        int n = -1;
        float f = 100000.0f;
        int n2 = fArray.length;
        for (int i = 0; i < n2; ++i) {
            if (!(fArray[i] < f) || this.abc(sFGUIDArray[i], sFGUIDArray2[i])) continue;
            n = i;
            f = fArray[i];
        }
        if (n >= 0) {
            // empty if block
        }
        return n;
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (mrn2.qvs() == null) {
            nhv.aav(5, "SFFlameThrowerFO", "handleLineContainmentResponse() RequestGUID is null.");
            return;
        }
        if (mrn2.ajev == null) {
            nhv.aav(5, "SFFlameThrowerFO", "handleLineContainmentResponse() ObjectGUIDs array is null.");
            return;
        }
        if (mrn2.bncs == null) {
            nhv.aav(5, "SFFlameThrowerFO", "handleLineContainmentResponse() OwnerObjectGUIDs array is null.");
            return;
        }
        if (mrn2.bldl == null) {
            nhv.aav(5, "SFFlameThrowerFO", "handleLineContainmentResponse() Distances array is null.");
            return;
        }
        if (mrn2.aghs == null) {
            nhv.aav(5, "SFFlameThrowerFO", "handleLineContainmentResponse() Positions array is null.");
            return;
        }
        if (mrn2.ResourceTypes == null) {
            nhv.aav(5, "SFFlameThrowerFO", "handleLineContainmentResponse() ResourceTypes array is null.");
            return;
        }
        if (mrn2.bnct == null) {
            nhv.aav(5, "SFFlameThrowerFO", "handleLineContainmentResponse() HitLocations array is null.");
            return;
        }
        SFGUID[] sFGUIDArray = mrn2.ajev;
        SFGUID[] sFGUIDArray2 = mrn2.bncs;
        float[] fArray = mrn2.bldl;
        SFVector3[] sFVector3Array = mrn2.aghs;
        int[] nArray = mrn2.ResourceTypes;
        int[] nArray2 = mrn2.bnct;
        assert (sFGUIDArray2 != null);
        assert (nArray != null);
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (sFGUIDArray.length == nArray.length);
        assert (sFGUIDArray.length == sFVector3Array.length);
        assert (sFGUIDArray.length == nArray2.length);
        int n = -1;
        if (sFGUIDArray.length <= 0 || fArray.length <= 0 || (n = this.aaa(fArray, sFGUIDArray, sFGUIDArray2)) < 0) {
            // empty if block
        }
        SFVector3 sFVector3 = null;
        if (n >= 0) {
            sFVector3 = sFVector3Array[n];
            if (this.nli.xko > 0) {
                this.aab(this.nli.xko, this.nli.ahux, sFVector3);
            }
        } else {
            sFVector3 = new SFVector3(this.nli.Direction);
            sFVector3.multiply(this.nli.etu);
            sFVector3.add(this.nli.Position);
            if (this.nli.xko > 0) {
                this.aab(this.nli.xko, this.nli.ahux, sFVector3);
            }
        }
        this.icy = this.MessageDelegator.fcs().TotalTime;
        this.setRadius(this.nli.Radius);
        this.adc(sFVector3);
        this.apw(null);
        this.aax(this.nli.nkm);
        this.ads(this.icy + this.nli.Duration);
        this.Active = true;
        this.njk = ner.rzk();
        this.fdi();
    }

    private void apz(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes = SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT;
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = this.nli.ahuy;
        fnp2.SourceObjectGUID = this.nli.SourceObjectGUID;
        fnp2.TargetObjectGUID = sFGUID;
        fnp2.hjk = this.nli.hjk;
        fnp2.drr = this.nli.drr;
        fnp2.hjl = this.nli.hjl;
        fnp2.hjm = this.nli.hjm;
        fnp2.xsw = this.nli.xsw;
        fnp2.Magnitude = this.nli.Magnitude;
        fnp2.Duration = this.nli.Duration;
        fnp2.ahui = this.nli.ahui;
        fnp2.aaa(sFSkillConstants$HitLocationTypes);
        fnp2.hjo = this.nli.hjo;
        fnp2.EffectType = this.nli.EffectType;
        fnp2.hji = this.nli.hji;
        fnp2.xku = this.nli.xku;
        fnp2.EffectDuration = this.nli.EffectDuration;
        fnp2.ahul = this.nli.ahul;
        fnp2.ahum = this.nli.ahum;
        fnp2.ahun = this.nli.ahun;
        fnp2.xsx = this.nli.xsx;
        fnp2.SourcePosition = this.nli.SourcePosition;
        this.MessageDelegator.abf(fnp2);
        if (this.nli.ahuk <= 0) {
            return;
        }
        fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = this.nli.ahuy;
        fnp2.SourceObjectGUID = this.nli.SourceObjectGUID;
        fnp2.TargetObjectGUID = sFGUID;
        fnp2.hjk = this.nli.hjk;
        fnp2.drr = this.nli.drr;
        fnp2.hjl = this.nli.hjl;
        fnp2.hjm = this.nli.hjm;
        fnp2.xsw = this.nli.xsw;
        fnp2.Magnitude = this.nli.Magnitude;
        fnp2.Duration = this.nli.Duration;
        fnp2.ahui = this.nli.ahui;
        fnp2.aaa(sFSkillConstants$HitLocationTypes);
        fnp2.hjo = this.nli.hjo;
        fnp2.EffectType = this.nli.ahuk;
        fnp2.hji = this.nli.hji;
        fnp2.xku = this.nli.xku;
        fnp2.EffectDuration = this.nli.EffectDuration;
        fnp2.ahul = this.nli.ahul;
        fnp2.ahum = this.nli.ahum;
        fnp2.ahun = this.nli.ahun;
        fnp2.xsx = this.nli.xsx;
        fnp2.SourcePosition = this.nli.SourcePosition;
        this.MessageDelegator.abf(fnp2);
    }

    private void fdm() {
        assert (this.nli != null);
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(this.nli.Position);
        mhp2.agl(this.nli.Direction);
        mhp2.setLength(this.nli.etu);
        this.MessageDelegator.aaa(mhp2);
    }

    private void aab(int n, SFGUID sFGUID, SFVector3 sFVector3) {
        assert (n > 0);
        assert (sFVector3 != null);
        assert (this.nli.ahux != null);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfx);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        gsk2.ays(true);
        gsk2.setTargetObjectGUID(sFGUID);
        gsk2.adm(new SFVector3(sFVector3));
        int n2 = 1;
        gsk2.setSourceObjectGUID(this.nli.ahux);
        gsk2.adl(this.nli.SourcePosition);
        gsk2.ctm(n2 |= 2);
        this.MessageDelegator.abd(gsk2);
    }

    private boolean abc(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (sFGUID2.equals(net.boys)) {
            return false;
        }
        if (sFGUID2.equals(this.nli.ahux)) {
            return true;
        }
        return SFDarkfallConfig.sah() && sFGUID2.getNodeID() != 3;
    }
}

