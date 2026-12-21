// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bwd
extends bvy
implements bwi,
cgj {
    private bwg njn = null;
    private boolean njo = false;
    private int dah = 1;
    private fnj njj = null;
    private Map njp = ner.rzk();
    private Map njq = ner.rzk();

    public bwd() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.AREA_INFINITE_EFFECT;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9224) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "doFunction() FunctionMessage is not a SFFunctionAreaEffectMessage.");
            nhv.aav(5, "SFAreaInfiniteEffectFO", "doFunction() FromGUID=" + String.valueOf(foo2.aej()) + " Message is: " + foo2.getClass().getName());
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
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.njo) {
            return;
        }
        if (!this.njq.isEmpty()) {
            return;
        }
        Iterator iterator = this.njp.values().iterator();
        while (iterator.hasNext()) {
            bwj bwj2 = (bwj)iterator.next();
            if (!bwj2.fdl()) continue;
            iterator.remove();
            this.aab(bwj2);
        }
        if (this.njp.isEmpty()) {
            if (this.njj.lbw()) {
                this.aaa(this.njj, true);
            }
            this.fdb();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            case 11034: {
                this.aai((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(foa foa2) {
        if (foa2.nhn == -1) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionObjectDataMessage() MessageTag is invalid.");
            return;
        }
        if (foa2.ahvq == null) {
            nhv.aav(5, "SFAreaDurationEffectFO", "handleFunctionObjectDataMessage() TargetPhysicalObjectGUID is null.");
            return;
        }
        if (foa2.njt == null) {
            nhv.aav(5, "SFAreaDurationEffectFO", "handleFunctionObjectDataMessage() TargetMeshObjectGUID is null.");
            return;
        }
        if (foa2.nlw == null || foa2.nlw.length == 0) {
            nhv.aav(5, "SFAreaDurationEffectFO", "handleFunctionObjectDataMessage() ModifierGUIDs array is null or empty.");
            return;
        }
        int n = foa2.nhn;
        bwj bwj2 = (bwj)this.njq.get(n);
        if (bwj2 == null) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionObjectDataMessage() No areatargetinfo mapped to " + n);
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionObjectDataMessage() PhysicalObjectGUID=" + String.valueOf(foa2.ahvq) + " MeshObjectGUID=" + String.valueOf(foa2.njt));
            assert (false);
            this.aaa(foa2.ahvq, foa2.nlw);
            return;
        }
        if (bwj2.nlc == n) {
            bwj2.nlc = 0;
            bwj2.nld = foa2.nlw;
        } else if (bwj2.nlf == n) {
            bwj2.nlf = 0;
            bwj2.nlg = foa2.nlw;
        } else {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionObjectDataMessage() Invalid messagetag received: " + n);
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionObjectDataMessage() " + String.valueOf(bwj2));
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionObjectDataMessage() OneMT=" + bwj2.nlc + " TwoMT=" + bwj2.nlf);
            assert (false);
            this.aaa(foa2.ahvq, foa2.nlw);
            return;
        }
        if (bwj2.nla == null) {
            bwj2.nla = foa2.ahvq;
        }
        if (bwj2.fdl() && !bwj2.nkz) {
            this.njp.remove(bwj2.nkw);
            this.aab(bwj2);
        }
    }

    @Override
    protected final void fda() {
        if (!this.njo) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionStopMessage() AreaSensor is not active for " + String.valueOf(this.GUID));
            return;
        }
        this.njn.fdg();
        this.njn = null;
        this.njo = false;
        if (this.njq.isEmpty() && this.njp.isEmpty()) {
            if (this.njj.lbw()) {
                this.aaa(this.njj, true);
            }
            this.fdb();
        }
    }

    private void aai(gxy gxy2) {
        if (gxy2.ahrv <= 0) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleSystemSendingErrorMessage() ErrorType is invalid.");
            return;
        }
        if (gxy2.akci <= 0) {
            nhv.aav(5, "SFFunctionObject", "handleSystemSendingErrorMessage() FailedMessageType is invalid.");
            return;
        }
        if (gxy2.akcj <= 0) {
            nhv.aav(5, "SFFunctionObject", "handleSystemSendingErrorMessage() FailedMessageTag is invalid.");
            return;
        }
        if (gxy2.akck == null) {
            nhv.aav(5, "SFFunctionObject", "handleSystemSendingErrorMessage() FailedFromGUID is null.");
            return;
        }
        if (gxy2.akcl == null) {
            nhv.aav(5, "SFFunctionObject", "handleSystemSendingErrorMessage() FailedToGUID is null.");
            return;
        }
        if (gxy2.akci != 9227) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleSystemSendingErrorMessage() Invalid failedmessagetype provided: " + gxy2.akci);
            return;
        }
        int n = gxy2.akcj;
        bwj bwj2 = (bwj)this.njq.remove(n);
        if (bwj2 == null) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleSystemSendingErrorMessage() No areatargetinfo mapped to " + n);
            assert (false);
            return;
        }
        if (bwj2.nlc == n) {
            bwj2.nlb = 0;
            bwj2.nlc = 0;
            bwj2.nld = null;
        } else if (bwj2.nlf == n) {
            bwj2.nle = 0;
            bwj2.nlf = 0;
            bwj2.nlg = null;
        } else {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleSystemSendingErrorMessage() Invalid messagetag received: " + n);
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleSystemSendingErrorMessage() " + String.valueOf(bwj2));
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleSystemSendingErrorMessage() OneMT=" + bwj2.nlc + " TwoMT=" + bwj2.nlf);
            assert (false);
            return;
        }
    }

    private void aaa(fnl fnl2) {
        if (fnl2.nhn == -1) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() MessageTag is invalid.");
            return;
        }
        if (fnl2.hig <= 0) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (fnl2.TargetObjectGUID == null) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() TargetObjectGUID is null.");
            return;
        }
        int n = fnl2.nhn;
        bwj bwj2 = (bwj)this.njq.remove(n);
        if (bwj2 == null) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() No areatargetinfo mapped to " + n);
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() TargetObjectGUID=" + String.valueOf(fnl2.TargetObjectGUID));
            assert (false);
            return;
        }
        if (bwj2.nlb == n) {
            bwj2.nlb = 0;
            if (!fnl2.ahuc) {
                assert (bwj2.nlc > 0);
                assert (bwj2.nld == null);
                bwj2.nlc = 0;
            }
        } else if (bwj2.nle == n) {
            bwj2.nle = 0;
            if (!fnl2.ahuc) {
                assert (bwj2.nlf > 0);
                assert (bwj2.nlg == null);
                bwj2.nlf = 0;
            }
        } else {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() Invalid messagetag received: " + n);
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() " + String.valueOf(bwj2));
            nhv.aav(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() OneMT=" + bwj2.nlb + " TwoMT=" + bwj2.nle);
            assert (false);
            return;
        }
    }

    private void aaa(bwj bwj2) {
        assert (bwj2 != null);
        SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes = this.njj.lbs();
        if (kps.adz(this.njj.hjm, SFSkillConstants.wdl)) {
            sFSkillConstants$HitLocationTypes = SFSkillConstants$HitLocationTypes.NO_HIT;
        }
        bwj2.nlc = bwj2.nlb = this.dah++;
        this.njq.put(bwj2.nlb, bwj2);
        fnp fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.acom = true;
        fnp2.nhn = bwj2.nlb;
        fnp2.ahvp |= 2;
        fnp2.ahvp |= 8;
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
        bwj2.nlf = bwj2.nle = this.dah++;
        this.njq.put(bwj2.nle, bwj2);
        fnp2 = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        fnp2.acom = true;
        fnp2.nhn = bwj2.nle;
        fnp2.ahvp |= 2;
        fnp2.ahvp |= 8;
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

    private void aab(bwj bwj2) {
        assert (bwj2 != null);
        assert (bwj2.fdl());
        if (bwj2.nld != null) {
            this.aaa(bwj2.nla, bwj2.nld);
        }
        if (bwj2.nlg != null) {
            this.aaa(bwj2.nla, bwj2.nlg);
        }
    }

    private void aaa(SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        gbh gbh2 = (gbh)this.MessageDelegator.aap(5379, this.GUID, sFGUID);
        gbh2.airo = true;
        gbh2.nlw = sFGUIDArray;
        this.MessageDelegator.abd(gbh2);
    }

    @Override
    public void aac(bwj bwj2) {
        bwj bwj3 = (bwj)this.njp.get(bwj2.nkw);
        if (bwj3 != null) {
            if (!bwj3.nkz) {
                bwj3.nkz = true;
            }
            return;
        }
        this.njp.put(bwj2.nkw, bwj2);
        this.aaa(bwj2);
    }

    @Override
    public void apu(SFGUID sFGUID) {
        bwj bwj2 = (bwj)this.njp.get(sFGUID);
        if (bwj2 == null) {
            nhv.aav(5, "SFAreaInfiniteEffectFO", "notifyObjectLeftArea() Could not find areatargetinfo for " + String.valueOf(sFGUID));
            return;
        }
        if (bwj2.fdl()) {
            this.njp.remove(bwj2.nkw);
            this.aab(bwj2);
        } else {
            bwj2.nkz = false;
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

