// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class bwe
extends bvy {
    private boolean njs = true;
    private fnj njj = null;
    private SFGUID njt = null;
    private boolean nju = false;
    private Map njv = ner.rzk();
    private boolean njw = false;
    private static SFListItemTree caw = SFGamelogicInfo.sbv();

    public bwe() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.AREA_INSTANT_EFFECT;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFAreaInstantEffectFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9224) {
            nhv.aav(5, "SFAreaInstantEffectFO", "doFunction() FunctionMessage is not a SFFunctionAreaEffectMessage.");
            nhv.aav(5, "SFAreaInstantEffectFO", "doFunction() FromGUID=" + String.valueOf(foo2.aej()) + " Message is: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.njj = (fnj)foo2;
        if (this.njj.njt != null) {
            this.njt = this.njj.njt;
        }
        this.fdd();
    }

    private boolean aaa(SFPhysicalObject sFPhysicalObject, SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            nhv.aav(0, "SFPerformAdvancedEffectFO", "checkIfSpellIsReflected() CauseobjectGUID is null.");
            assert (false);
            return false;
        }
        if (n <= 0) {
            nhv.aav(0, "SFPerformAdvancedEffectFO", "checkIfSpellIsReflected() SessionID is invalid.");
            assert (false);
            return false;
        }
        afz afz2 = (afz)sFPhysicalObject.gvx().acz(1376);
        if (afz2 == null) {
            return false;
        }
        if (afz2.apd() == null) {
            if (afz2.aoa()) {
                nhv.aav(0, "SFPerformAdvancedEffectFO", "checkIfSpellIsReflected() Storing values in attribute '" + afz2.anh() + "'");
                nhv.aav(0, "SFPerformAdvancedEffectFO", "checkIfSpellIsReflected() CauseObjectGUID=" + String.valueOf(sFGUID) + " SessionID=" + n);
                afz2.abl(sFGUID);
                afz2.aeu(n);
                sFPhysicalObject.gvz().anu();
                return true;
            }
            return false;
        }
        if (!afz2.apd().equals(sFGUID)) {
            return false;
        }
        return afz2.ape() == n;
    }

    @Override
    public final void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4867: {
                this.aaa((mrr)sFResponseBase);
                break;
            }
            default: {
                nhv.aav(5, "SFAreaInstantEffectFO", "receiveResponse() Unhandled response received: " + sFResponseBase.getClass().getName());
                return;
            }
        }
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, int n, SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes, boolean bl) {
        n = this.adi(sFGUID2, n);
        if (!this.amf(sFVector3)) {
            return;
        }
        if (this.emc(n)) {
            return;
        }
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFVector3 != null);
        assert (sFSkillConstants$HitLocationTypes != null);
        if (this.aaa(sFGUID2, n, this.njj.nkm) && !dlq.afc(this.njj.hjl, n)) {
            return;
        }
        if (bl && sFSkillConstants$HitLocationTypes == SFSkillConstants$HitLocationTypes.HIT_IN_THE_BACK) {
            sFSkillConstants$HitLocationTypes = SFSkillConstants$HitLocationTypes.NO_HIT;
        }
        this.aaa(sFGUID2, sFVector3, n, sFSkillConstants$HitLocationTypes);
    }

    private void aaa(mrr mrr2) {
        SFGUID[] sFGUIDArray = mrr2.ajev;
        SFGUID[] sFGUIDArray2 = mrr2.bncs;
        int[] nArray = mrr2.ResourceTypes;
        SFVector3[] sFVector3Array = mrr2.aghs;
        int[] nArray2 = mrr2.bnct;
        boolean bl = kps.adz(this.njj.hjm, SFSkillConstants.wdl);
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            if (this.njt == null) {
                this.fdb();
                return;
            }
            this.aaa(this.njt, this.njt, this.njj.Position, this.njj.TargetResourceType, this.njj.lbs(), false);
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
            if (this.njt != null && this.njt.equals(sFGUIDArray2[i])) {
                this.aaa(this.njt, this.njt, this.njj.Position, this.njj.TargetResourceType, this.njj.lbs(), false);
                this.njt = null;
                continue;
            }
            SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes = SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(nArray2[i]);
            this.aaa(sFGUIDArray[i], sFGUIDArray2[i], sFVector3Array[i], nArray[i], sFSkillConstants$HitLocationTypes, bl);
        }
        if (this.njt != null) {
            this.aaa(this.njt, this.njt, this.njj.Position, this.njj.TargetResourceType, this.njj.lbs(), false);
        }
        this.njw = true;
    }

    private void aaa(SFGUID sFGUID, SFVector3 sFVector3, int n, SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes) {
        assert (sFGUID != null);
        assert (sFSkillConstants$HitLocationTypes != null);
        nfl nfl2 = (nfl)caw.dxj(this.njj.EffectType);
        boolean bl = caw.adz(nfl2.getType(), bsb.mpo);
        boolean bl2 = this.njj.hjk.equalsObjectSpace(sFGUID);
        if (bl2 && ctn.ezy(this.njj.hjm)) {
            return;
        }
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.apq(this.njj.TargetObjectGUID);
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFAreaInstantEffectFO", "performEffect() TargetObject " + String.valueOf(this.njj.TargetObjectGUID) + " was not found.");
            return;
        }
        this.njv.put(sFGUID.getObjectSpaceGUID(), new bwf(this, sFGUID, sFVector3, n, sFSkillConstants$HitLocationTypes));
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(sFVector3);
        this.ayr(sFGUID.getObjectSpaceGUID());
    }

    private void ayr(int n) {
        boolean bl;
        bwf bwf2 = (bwf)this.njv.remove(n);
        if (bwf2 == null) {
            this.fde();
            return;
        }
        float f = SFVector3.distance(this.njj.Position, bwf2.Position);
        if (this.njj.ahtx) {
            // empty if block
        }
        float f2 = 1.0f;
        if (!this.njj.ahtx && f > this.njj.Radius * 0.3f) {
            f2 = nhd.aax(1.0f - f / (this.njj.Radius * 1.725f), 0.25f, 1.0f);
        }
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = this.njj.xki;
        fnp2.SourceObjectGUID = this.njj.SourceObjectGUID;
        fnp2.TargetObjectGUID = bwf2.njy;
        fnp2.hjk = this.njj.hjk;
        fnp2.drr = this.njj.drr;
        fnp2.hjl = this.njj.hjl;
        fnp2.hjm = this.njj.hjm;
        fnp2.xsw = this.njj.xsw;
        fnp2.Magnitude = this.njj.Magnitude * f2;
        if (this.njj.cqua > 0.0f && SFResourceConstants.emt(bwf2.ResourceType)) {
            fnp2.Magnitude += this.njj.cqua;
        }
        fnp2.Duration = this.njj.Duration;
        fnp2.ahui = this.njj.ahui;
        fnp2.aaa(bwf2.njz);
        fnp2.hjo = this.njj.hjo;
        fnp2.EffectType = this.njj.EffectType;
        fnp2.hji = this.njj.hji;
        fnp2.xku = this.njj.xku;
        fnp2.EffectDuration = this.njj.EffectDuration;
        fnp2.ahul = this.njj.ahul;
        fnp2.ahum = this.njj.ahum;
        fnp2.ahun = this.njj.ahun;
        fnp2.xsx = this.njj.xsx;
        fnp2.xsy = this.njj.xsy;
        fnp2.lgd = this.njj.lgd;
        fnp2.CauseObjectAlignmentSuspicious = this.njj.CauseObjectAlignmentSuspicious;
        fnp2.CauseObjectRaceAlliance = this.njj.CauseObjectRaceAlliance;
        fnp2.CauseObjectLawful = this.njj.CauseObjectLawful;
        fnp2.CauseObjectDuelData = this.njj.CauseObjectDuelData;
        fnp2.egp = this.njj.egp;
        fnp2.pey = this.njj.pey;
        fnp2.xsz = this.njj.xsz;
        fnp2.SourcePosition = this.njj.SourcePosition;
        if (bsb.clwx > 0 && this.njj.ahuk == bsb.clwx) {
            fnp2.ahuk = this.njj.ahuk;
        }
        this.MessageDelegator.abf(fnp2);
        if (this.njj.ahui > 0.0f && SFResourceConstants.bqz(bwf2.ResourceType)) {
            gqt gqt2 = (gqt)this.MessageDelegator.aap(4621, this.GUID, net.bpck);
            gqt2.Center = this.njj.Position;
            gqt2.hjl = this.njj.hjl;
            gqt2.aom = bwf2.njy;
            gqt2.ajra = bwf2.Position;
            gqt2.xtt = this.njj.ahui;
            gqt2.Radius = this.njj.Radius;
            gqt2.ajqy = this.njj.lgd;
            gqt2.CauseObjectAlignmentSuspicious = this.njj.CauseObjectAlignmentSuspicious;
            gqt2.CauseObjectRaceAlliance = this.njj.CauseObjectRaceAlliance;
            gqt2.CauseObjectDuelData = this.njj.CauseObjectDuelData;
            gqt2.CauseObjectLawful = this.njj.CauseObjectLawful;
            gqt2.hjk = this.njj.hjk;
            this.MessageDelegator.abd(gqt2);
        }
        boolean bl2 = bl = bsb.clwx > 0 && this.njj.ahuk == bsb.clwx;
        if (this.njj.ahuk > 0 && (!bl || SFResourceConstants.buq(bwf2.ResourceType) || qsz.etr(bwf2.ResourceType))) {
            fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
            fnp2.hig = this.njj.xki;
            fnp2.SourceObjectGUID = this.njj.SourceObjectGUID;
            fnp2.TargetObjectGUID = bwf2.njy;
            fnp2.hjk = this.njj.hjk;
            fnp2.drr = this.njj.drr;
            fnp2.hjl = this.njj.hjl;
            fnp2.hjm = this.njj.hjm;
            fnp2.xsw = this.njj.xsw;
            fnp2.Magnitude = this.njj.Magnitude * f2;
            fnp2.Duration = this.njj.Duration;
            fnp2.ahui = this.njj.ahui;
            fnp2.aaa(bwf2.njz);
            fnp2.hjo = this.njj.hjo;
            fnp2.EffectType = this.njj.ahuk;
            fnp2.hji = this.njj.hji;
            fnp2.xku = this.njj.xku;
            fnp2.EffectDuration = this.njj.EffectDuration;
            fnp2.ahul = this.njj.ahul;
            fnp2.ahum = this.njj.ahum;
            fnp2.ahun = this.njj.ahun;
            fnp2.xsx = this.njj.xsx;
            fnp2.xsy = this.njj.xsy;
            fnp2.lgd = this.njj.lgd;
            fnp2.CauseObjectAlignmentSuspicious = this.njj.CauseObjectAlignmentSuspicious;
            fnp2.CauseObjectRaceAlliance = this.njj.CauseObjectRaceAlliance;
            fnp2.CauseObjectLawful = this.njj.CauseObjectLawful;
            fnp2.CauseObjectDuelData = this.njj.CauseObjectDuelData;
            fnp2.egp = this.njj.egp;
            fnp2.SourcePosition = this.njj.SourcePosition;
            fnp2.xsz = this.njj.xsz;
            if (bl) {
                fnp2.aaa(SFSkillConstants$HitLocationTypes.NO_HIT);
                if (this.njj.cmae <= 0.0f) {
                    nhv.aav(5, "SFAreaInstantEffectFO", "performFinalEffect() Communion blast from " + String.valueOf(this.njj.SourceObjectGUID) + " carries no heal share - Communion heals for nothing");
                }
                fnp2.Magnitude *= this.njj.cmae;
                fnp2.ahvp |= 0x10;
            }
            this.MessageDelegator.abf(fnp2);
        }
        this.fde();
    }

    private boolean emc(int n) {
        if (this.njj == null || !SFResourceConstants.euj(n)) {
            return false;
        }
        int n2 = this.njj.hjm;
        return SFSkillConstants.ckop > 0 && n2 == SFSkillConstants.ckop || SFSkillConstants.ckoq > 0 && n2 == SFSkillConstants.ckoq;
    }

    private boolean amf(SFVector3 sFVector3) {
        float f;
        aiq aiq2;
        if (SFSkillConstants.ckop <= 0 || this.njj == null || this.njj.hjm != SFSkillConstants.ckop) {
            return true;
        }
        if (sFVector3 == null || this.njj.hjk == null) {
            return true;
        }
        SFObject sFObject = this.apq(this.njj.hjk);
        if (!(sFObject instanceof SFPhysicalObject)) {
            return true;
        }
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)sFObject;
        if (sFPhysicalObject.gdz() == null || sFPhysicalObject.gdz().gax() == null) {
            return true;
        }
        if (sFPhysicalObject.dpd()) {
            return true;
        }
        float f2 = sFPhysicalObject.gdz().gax().shr();
        float f3 = bda.aaa(sFPhysicalObject.gdz().gav(), f2, sFVector3);
        if (f3 > 0.7854f) {
            return false;
        }
        return !(sFPhysicalObject instanceof cux) || (aiq2 = ((cux)sFPhysicalObject).bes()) == null || aiq2.vin() == null || !((f = aiq2.vin().waw()) > 0.0f) || !(SFVector3.distance(sFPhysicalObject.gdz().gav(), sFVector3) > f);
    }

    private void fdd() {
        assert (this.njj != null);
        mhu mhu2 = (mhu)this.MessageDelegator.aae(2819);
        mhu2.afs = this.GUID;
        mhu2.ajnu = false;
        mhu2.bkqx = 0;
        mhu2.agbk = this.njj.Position;
        mhu2.SphereRadius = this.njj.Radius;
        mhu2.nkn = this.njj.nkn;
        mhu2.bkta = 10;
        mhu2.bktb = false;
        mhu2.ObjectType = 0;
        if (this.njj.xsu != null) {
            mhu2.bkrg = new SFGUID[]{this.njj.xsu};
        }
        this.MessageDelegator.aaa(mhu2);
    }

    private void fde() {
        if (this.njw && this.njv.isEmpty()) {
            this.fdb();
        }
    }
}

