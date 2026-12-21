// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class cha
extends epa
implements lau,
lct {
    private fob dEj = null;
    private boolean dzb = false;
    private int jV = 1;
    private jic bsP = null;
    private Map dEk = kvs.cgz();
    private Map dEl = kvs.cgz();

    public cha() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.AREA_INFINITE_EFFECT;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9224) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "doFunction() FunctionMessage is not a SFFunctionAreaEffectMessage.");
            dkh.c(5, "SFAreaInfiniteEffectFO", "doFunction() FromGUID=" + ayz2.cC() + " Message is: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.bsP = (jic)ayz2;
        this.dEj = new fob(this);
        this.dEj.setGUID(this.MessageDelegator.DT());
        this.dEj.setRadius(this.bsP.Radius);
        this.dEj.ag(this.bsP.Position);
        this.dEj.eq(this.bsP.dzd);
        this.dEj.o(this.bsP.cOv);
        this.dEj.ek(this.bsP.dzf);
        this.MessageDelegator.a(this.dEj);
        this.dzb = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.dzb) {
            return;
        }
        if (!this.dEl.isEmpty()) {
            return;
        }
        Iterator iterator = this.dEk.values().iterator();
        while (iterator.hasNext()) {
            zn zn2 = (zn)iterator.next();
            if (!zn2.qF()) continue;
            iterator.remove();
            this.b(zn2);
        }
        if (this.dEk.isEmpty()) {
            if (this.bsP.Cq()) {
                this.a(this.bsP, true);
            }
            this.aAC();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 9219: {
                this.a((aw)sFMessageBase);
                break;
            }
            case 11034: {
                this.d((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(afs afs2) {
        if (afs2.bu == -1) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionObjectDataMessage() MessageTag is invalid.");
            return;
        }
        if (afs2.apV == null) {
            dkh.c(5, "SFAreaDurationEffectFO", "handleFunctionObjectDataMessage() TargetPhysicalObjectGUID is null.");
            return;
        }
        if (afs2.IU == null) {
            dkh.c(5, "SFAreaDurationEffectFO", "handleFunctionObjectDataMessage() TargetMeshObjectGUID is null.");
            return;
        }
        if (afs2.apW == null || afs2.apW.length == 0) {
            dkh.c(5, "SFAreaDurationEffectFO", "handleFunctionObjectDataMessage() ModifierGUIDs array is null or empty.");
            return;
        }
        int n2 = afs2.bu;
        zn zn2 = (zn)this.dEl.get(n2);
        if (zn2 == null) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionObjectDataMessage() No areatargetinfo mapped to " + n2);
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionObjectDataMessage() PhysicalObjectGUID=" + afs2.apV + " MeshObjectGUID=" + afs2.IU);
            assert (false);
            this.a(afs2.apV, afs2.apW);
            return;
        }
        if (zn2.aaw == n2) {
            zn2.aaw = 0;
            zn2.aax = afs2.apW;
        } else if (zn2.aaz == n2) {
            zn2.aaz = 0;
            zn2.aaA = afs2.apW;
        } else {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionObjectDataMessage() Invalid messagetag received: " + n2);
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionObjectDataMessage() " + zn2);
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionObjectDataMessage() OneMT=" + zn2.aaw + " TwoMT=" + zn2.aaz);
            assert (false);
            this.a(afs2.apV, afs2.apW);
            return;
        }
        if (zn2.aau == null) {
            zn2.aau = afs2.apV;
        }
        if (zn2.qF() && !zn2.aat) {
            this.dEk.remove(zn2.bp);
            this.b(zn2);
        }
    }

    @Override
    protected final void aec() {
        if (!this.dzb) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionStopMessage() AreaSensor is not active for " + this.GUID);
            return;
        }
        this.dEj.aER();
        this.dEj = null;
        this.dzb = false;
        if (this.dEl.isEmpty() && this.dEk.isEmpty()) {
            if (this.bsP.Cq()) {
                this.a(this.bsP, true);
            }
            this.aAC();
        }
    }

    private void d(lpv lpv2) {
        if (lpv2.aXI <= 0) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleSystemSendingErrorMessage() ErrorType is invalid.");
            return;
        }
        if (lpv2.lqO <= 0) {
            dkh.c(5, "SFFunctionObject", "handleSystemSendingErrorMessage() FailedMessageType is invalid.");
            return;
        }
        if (lpv2.lqP <= 0) {
            dkh.c(5, "SFFunctionObject", "handleSystemSendingErrorMessage() FailedMessageTag is invalid.");
            return;
        }
        if (lpv2.lqQ == null) {
            dkh.c(5, "SFFunctionObject", "handleSystemSendingErrorMessage() FailedFromGUID is null.");
            return;
        }
        if (lpv2.lqR == null) {
            dkh.c(5, "SFFunctionObject", "handleSystemSendingErrorMessage() FailedToGUID is null.");
            return;
        }
        if (lpv2.lqO != 9227) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleSystemSendingErrorMessage() Invalid failedmessagetype provided: " + lpv2.lqO);
            return;
        }
        int n2 = lpv2.lqP;
        zn zn2 = (zn)this.dEl.remove(n2);
        if (zn2 == null) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleSystemSendingErrorMessage() No areatargetinfo mapped to " + n2);
            assert (false);
            return;
        }
        if (zn2.aaw == n2) {
            zn2.aav = 0;
            zn2.aaw = 0;
            zn2.aax = null;
        } else if (zn2.aaz == n2) {
            zn2.aay = 0;
            zn2.aaz = 0;
            zn2.aaA = null;
        } else {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleSystemSendingErrorMessage() Invalid messagetag received: " + n2);
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleSystemSendingErrorMessage() " + zn2);
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleSystemSendingErrorMessage() OneMT=" + zn2.aaw + " TwoMT=" + zn2.aaz);
            assert (false);
            return;
        }
    }

    private void a(aw aw2) {
        if (aw2.bu == -1) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() MessageTag is invalid.");
            return;
        }
        if (aw2.bt <= 0) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (aw2.TargetObjectGUID == null) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() TargetObjectGUID is null.");
            return;
        }
        int n2 = aw2.bu;
        zn zn2 = (zn)this.dEl.remove(n2);
        if (zn2 == null) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() No areatargetinfo mapped to " + n2);
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() TargetObjectGUID=" + aw2.TargetObjectGUID);
            assert (false);
            return;
        }
        if (zn2.aav == n2) {
            zn2.aav = 0;
            if (!aw2.bs) {
                assert (zn2.aaw > 0);
                assert (zn2.aax == null);
                zn2.aaw = 0;
            }
        } else if (zn2.aay == n2) {
            zn2.aay = 0;
            if (!aw2.bs) {
                assert (zn2.aaz > 0);
                assert (zn2.aaA == null);
                zn2.aaz = 0;
            }
        } else {
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() Invalid messagetag received: " + n2);
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() " + zn2);
            dkh.c(5, "SFAreaInfiniteEffectFO", "handleFunctionCompletionResultMessage() OneMT=" + zn2.aav + " TwoMT=" + zn2.aay);
            assert (false);
            return;
        }
    }

    private void a(zn zn2) {
        assert (zn2 != null);
        SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes = this.bsP.bjk();
        if (Xl.isDescendant(this.bsP.IY, arc.aSL)) {
            sFSkillConstants$HitLocationTypes = SFSkillConstants$HitLocationTypes.NO_HIT;
        }
        zn2.aaw = zn2.aav = this.jV++;
        this.dEl.put(zn2.aav, zn2);
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.jse = true;
        gsx2.bu = zn2.aav;
        gsx2.aYS |= 2;
        gsx2.aYS |= 8;
        gsx2.bt = this.bsP.cOw;
        gsx2.SourceObjectGUID = this.bsP.SourceObjectGUID;
        gsx2.TargetObjectGUID = zn2.bp;
        gsx2.IW = this.bsP.IW;
        gsx2.NG = this.bsP.NG;
        gsx2.IY = this.bsP.IY;
        gsx2.IZ = this.bsP.IZ;
        gsx2.Magnitude = this.bsP.Magnitude;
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
        gsx2.SourcePosition = null;
        this.MessageDelegator.w(gsx2);
        if (this.bsP.dYi <= 0) {
            return;
        }
        zn2.aaz = zn2.aay = this.jV++;
        this.dEl.put(zn2.aay, zn2);
        gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        gsx2.jse = true;
        gsx2.bu = zn2.aay;
        gsx2.aYS |= 2;
        gsx2.aYS |= 8;
        gsx2.bt = this.bsP.cOw;
        gsx2.SourceObjectGUID = this.bsP.SourceObjectGUID;
        gsx2.TargetObjectGUID = zn2.bp;
        gsx2.IW = this.bsP.IW;
        gsx2.NG = this.bsP.NG;
        gsx2.IY = this.bsP.IY;
        gsx2.IZ = this.bsP.IZ;
        gsx2.Magnitude = this.bsP.Magnitude;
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
        gsx2.SourcePosition = null;
        this.MessageDelegator.w(gsx2);
    }

    private void b(zn zn2) {
        assert (zn2 != null);
        assert (zn2.qF());
        if (zn2.aax != null) {
            this.a(zn2.aau, zn2.aax);
        }
        if (zn2.aaA != null) {
            this.a(zn2.aau, zn2.aaA);
        }
    }

    private void a(SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        hgs hgs2 = (hgs)this.MessageDelegator.a(5379, this.GUID, sFGUID);
        hgs2.hXf = true;
        hgs2.apW = sFGUIDArray;
        this.MessageDelegator.w(hgs2);
    }

    @Override
    public void c(zn zn2) {
        zn zn3 = (zn)this.dEk.get(zn2.bp);
        if (zn3 != null) {
            if (!zn3.aat) {
                zn3.aat = true;
            }
            return;
        }
        this.dEk.put(zn2.bp, zn2);
        this.a(zn2);
    }

    @Override
    public void ey(SFGUID sFGUID) {
        zn zn2 = (zn)this.dEk.get(sFGUID);
        if (zn2 == null) {
            dkh.c(5, "SFAreaInfiniteEffectFO", "notifyObjectLeftArea() Could not find areatargetinfo for " + sFGUID);
            return;
        }
        if (zn2.qF()) {
            this.dEk.remove(zn2.bp);
            this.b(zn2);
        } else {
            zn2.aat = false;
        }
    }

    @Override
    public void abT() {
        if (this.bsP.Cq()) {
            this.a(this.bsP, false);
        }
        this.dEj = null;
        this.dzb = false;
        this.aAC();
    }
}

