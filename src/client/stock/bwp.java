// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bwp
extends bvy {
    private fnw nln = null;

    public bwp() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.LINE_INSTANT_EFFECT;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFLineInstantEffectFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9233) {
            nhv.aav(5, "SFLineInstantEffectFO", "doFunction() FunctionMessage is not a SFFunctionLineEffectMessage.");
            nhv.aav(5, "SFLineInstantEffectFO", "doFunction() FromGUID=" + String.valueOf(foo2.aej()) + " Message is: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.nln = (fnw)foo2;
        this.fdm();
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                this.fdb();
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (mrn2.qvs() == null) {
            nhv.aav(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() RequestGUID is null.");
            return;
        }
        if (mrn2.ajev == null) {
            nhv.aav(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() ObjectGUIDs array is null.");
            return;
        }
        if (mrn2.bncs == null) {
            nhv.aav(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() OwnerObjectGUIDs array is null.");
            return;
        }
        if (mrn2.bldl == null) {
            nhv.aav(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() Distances array is null.");
            return;
        }
        if (mrn2.aghs == null) {
            nhv.aav(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() Positions array is null.");
            return;
        }
        if (mrn2.ResourceTypes == null) {
            nhv.aav(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() ResourceTypes array is null.");
            return;
        }
        if (mrn2.bnct == null) {
            nhv.aav(5, "SFLineInstantEffectFO", "handleLineContainmentResponse() HitLocations array is null.");
            return;
        }
        SFGUID[] sFGUIDArray = mrn2.ajev;
        SFGUID[] sFGUIDArray2 = mrn2.bncs;
        float[] fArray = mrn2.bldl;
        SFVector3[] sFVector3Array = mrn2.aghs;
        int[] nArray = mrn2.ResourceTypes;
        int[] nArray2 = mrn2.bnct;
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            return;
        }
        assert (sFGUIDArray2 != null);
        assert (nArray != null);
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (sFGUIDArray.length == nArray.length);
        assert (sFGUIDArray.length == sFVector3Array.length);
        assert (sFGUIDArray.length == nArray2.length);
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            if (this.aaa(sFGUIDArray2[i], nArray[i], this.nln.nkm)) continue;
            this.aaa(sFGUIDArray2[i], sFVector3Array[i], nArray[i], nArray2[i]);
        }
    }

    private void aaa(SFGUID sFGUID, SFVector3 sFVector3, int n, int n2) {
        assert (sFGUID != null);
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = this.nln.xki;
        fnp2.SourceObjectGUID = this.nln.SourceObjectGUID;
        fnp2.TargetObjectGUID = sFGUID;
        fnp2.hjk = this.nln.hjk;
        fnp2.drr = this.nln.drr;
        fnp2.hjl = this.nln.hjl;
        fnp2.hjm = this.nln.hjm;
        fnp2.xsw = this.nln.xsw;
        fnp2.Magnitude = this.nln.Magnitude;
        fnp2.Duration = this.nln.Duration;
        fnp2.ahui = this.nln.ahui;
        fnp2.aaa(SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(n2));
        fnp2.hjo = this.nln.hjo;
        fnp2.EffectType = this.nln.EffectType;
        fnp2.hji = this.nln.hji;
        fnp2.xku = this.nln.xku;
        fnp2.EffectDuration = this.nln.EffectDuration;
        fnp2.ahul = this.nln.ahul;
        fnp2.ahum = this.nln.ahum;
        fnp2.ahun = this.nln.ahun;
        fnp2.xsx = this.nln.xsx;
        fnp2.xsy = this.nln.xsy;
        fnp2.lgd = this.nln.lgd;
        fnp2.CauseObjectAlignmentSuspicious = this.nln.CauseObjectAlignmentSuspicious;
        fnp2.CauseObjectRaceAlliance = this.nln.CauseObjectRaceAlliance;
        fnp2.CauseObjectLawful = this.nln.CauseObjectLawful;
        fnp2.CauseObjectDuelData = this.nln.CauseObjectDuelData;
        fnp2.egp = this.nln.egp;
        fnp2.pey = this.nln.pey;
        fnp2.xsz = this.nln.xsz;
        fnp2.SourcePosition = this.nln.SourcePosition;
        this.MessageDelegator.abf(fnp2);
        if (this.nln.ahuk <= 0) {
            return;
        }
        fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = this.nln.xki;
        fnp2.SourceObjectGUID = this.nln.SourceObjectGUID;
        fnp2.TargetObjectGUID = sFGUID;
        fnp2.hjk = this.nln.hjk;
        fnp2.drr = this.nln.drr;
        fnp2.hjl = this.nln.hjl;
        fnp2.hjm = this.nln.hjm;
        fnp2.xsw = this.nln.xsw;
        fnp2.Magnitude = this.nln.Magnitude;
        fnp2.Duration = this.nln.Duration;
        fnp2.ahui = this.nln.ahui;
        fnp2.aaa(SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(n2));
        fnp2.hjo = this.nln.hjo;
        fnp2.EffectType = this.nln.ahuk;
        fnp2.hji = this.nln.hji;
        fnp2.xku = this.nln.xku;
        fnp2.EffectDuration = this.nln.EffectDuration;
        fnp2.ahul = this.nln.ahul;
        fnp2.ahum = this.nln.ahum;
        fnp2.ahun = this.nln.ahun;
        fnp2.xsx = this.nln.xsx;
        fnp2.xsy = this.nln.xsy;
        fnp2.lgd = this.nln.lgd;
        fnp2.CauseObjectAlignmentSuspicious = this.nln.CauseObjectAlignmentSuspicious;
        fnp2.CauseObjectRaceAlliance = this.nln.CauseObjectRaceAlliance;
        fnp2.CauseObjectLawful = this.nln.CauseObjectLawful;
        fnp2.CauseObjectDuelData = this.nln.CauseObjectDuelData;
        fnp2.egp = this.nln.egp;
        fnp2.pey = this.nln.pey;
        fnp2.xsz = this.nln.xsz;
        fnp2.SourcePosition = this.nln.SourcePosition;
        this.MessageDelegator.abf(fnp2);
    }

    private void fdm() {
        assert (this.nln != null);
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(this.nln.Position);
        mhp2.agl(this.nln.Direction);
        mhp2.setLength(this.nln.etu);
        this.MessageDelegator.aaa(mhp2);
    }
}

