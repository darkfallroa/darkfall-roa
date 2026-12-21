// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bwk
extends bvy
implements bwi,
cgj {
    private bwg njn = null;
    private boolean njo = false;
    private fnj njj = null;
    private double nku = 0.0;
    private Map njp = ner.rzk();

    public bwk() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.AREA_TIMED_EFFECT;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFAreaTimedEffectFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9224) {
            nhv.aav(5, "SFAreaTimedEffectFO", "doFunction() FunctionMessage is not a SFFunctionAreaEffectMessage.");
            nhv.aav(5, "SFAreaTimedEffectFO", "doFunction() FromGUID=" + String.valueOf(foo2.aej()) + " Message is: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.njj = (fnj)foo2;
        this.njn = new bwg(this);
        this.njn.setGUID(this.MessageDelegator.kbu());
        this.njn.setRadius(this.njj.Radius);
        this.njn.adc(this.njj.Position);
        this.njn.apw(this.njj.nkl);
        this.njn.aax(this.njj.nkm);
        this.njn.ajq(this.njj.nkn);
        this.MessageDelegator.aaa(this.njn);
        this.njo = true;
        this.nku = this.MessageDelegator.fcs().TotalTime + this.njj.Duration;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime >= this.nku) {
            this.njn.fdg();
            this.njn = null;
            this.njo = false;
            if (this.njj.lbw()) {
                this.aaa(this.njj, true);
            }
            this.fdb();
            return;
        }
        if (!this.njo) {
            return;
        }
        if (this.njp.isEmpty()) {
            return;
        }
        for (bwj bwj2 : this.njp.values()) {
            if (bwj2.njm > sFGameTime.TotalTime) continue;
            this.aaa(bwj2);
        }
    }

    private void aaa(bwj bwj2) {
        assert (bwj2 != null);
        SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes = this.njj.lbs();
        if (kps.adz(this.njj.hjm, SFSkillConstants.wdl)) {
            sFSkillConstants$HitLocationTypes = SFSkillConstants$HitLocationTypes.NO_HIT;
        }
        float f = SFVector3.distance(this.njj.Position, bwj2.nkx);
        bwj2.njm = this.MessageDelegator.fcs().TotalTime + this.njj.EffectDuration;
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = this.njj.xki;
        fnp2.SourceObjectGUID = this.njj.SourceObjectGUID;
        fnp2.TargetObjectGUID = bwj2.nkw;
        fnp2.hjk = this.njj.hjk;
        fnp2.drr = this.njj.drr;
        fnp2.hjl = this.njj.hjl;
        fnp2.hjm = this.njj.hjm;
        fnp2.xsw = this.njj.xsw;
        fnp2.Magnitude = this.njj.Magnitude;
        fnp2.Duration = this.njj.Duration;
        fnp2.ahui = this.njj.ahui;
        fnp2.aaa(sFSkillConstants$HitLocationTypes);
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
        fnp2.SourcePosition = null;
        this.MessageDelegator.abd(fnp2);
        if (this.njj.ahuk <= 0) {
            return;
        }
        fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.hig = this.njj.xki;
        fnp2.SourceObjectGUID = this.njj.SourceObjectGUID;
        fnp2.TargetObjectGUID = bwj2.nkw;
        fnp2.hjk = this.njj.hjk;
        fnp2.drr = this.njj.drr;
        fnp2.hjl = this.njj.hjl;
        fnp2.hjm = this.njj.hjm;
        fnp2.xsw = this.njj.xsw;
        fnp2.Magnitude = this.njj.Magnitude;
        fnp2.Duration = this.njj.Duration;
        fnp2.ahui = this.njj.ahui;
        fnp2.aaa(sFSkillConstants$HitLocationTypes);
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
        fnp2.SourcePosition = null;
        this.MessageDelegator.abd(fnp2);
    }

    @Override
    public void aac(bwj bwj2) {
        bwj bwj3 = (bwj)this.njp.get(bwj2.nkw);
        if (bwj3 != null) {
            nhv.aav(5, "SFAreaTimedEffectFO", "notifyObjectEnteredArea() Object already exists. Existing: " + String.valueOf(bwj3));
            nhv.aav(5, "SFAreaTimedEffectFO", "notifyObjectEnteredArea() New: " + String.valueOf(bwj2));
            assert (false);
            return;
        }
        this.njp.put(bwj2.nkw, bwj2);
        this.aaa(bwj2);
    }

    @Override
    public void apu(SFGUID sFGUID) {
        bwj bwj2 = (bwj)this.njp.remove(sFGUID);
        if (bwj2 == null) {
            return;
        }
    }

    @Override
    public void fdc() {
        if (this.njj.lbw()) {
            this.aaa(this.njj, false);
        }
        this.njn = null;
        this.njo = false;
        this.fdb();
    }
}

