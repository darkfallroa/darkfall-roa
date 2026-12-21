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

public class koq
extends cdd {
    private jic bsP = null;
    private boolean InfiniteDuration = false;
    private Map juz = null;
    private int jV = 1;

    public koq() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.AREA_DURATION_EFFECT;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c(5, "SFAreaDurationEffectFO", "doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9224) {
            dkh.c(5, "SFAreaDurationEffectFO", "doFunction() FunctionMessage is not a SFFunctionAreaEffectMessage.");
            dkh.c(5, "SFAreaDurationEffectFO", "doFunction() FromGUID=" + ayz2.cC() + " Message is: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.aye = this.MessageDelegator.yx().TotalTime;
        this.bsP = (jic)ayz2;
        this.setRadius(this.bsP.Radius);
        this.ag(this.bsP.Position);
        this.eq(this.bsP.dzd);
        this.o(this.bsP.cOv);
        this.ek(this.bsP.dzf);
        if (this.bsP.Duration == -2.0) {
            this.InfiniteDuration = true;
            this.T(this.bsP.Duration);
        } else {
            if (this.bsP.Duration <= 0.0) {
                dkh.c(5, "SFAreaDurationEffectFO", "doFunction() Duration is invalid.");
                this.aAC();
                return;
            }
            this.T(this.aye + this.bsP.Duration);
            this.juz = kvs.cgz();
        }
        this.abR();
    }

    @Override
    public final void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.juz == null || this.juz.isEmpty()) {
            return;
        }
        assert (!this.InfiniteDuration);
        Iterator iterator = this.juz.values().iterator();
        while (iterator.hasNext()) {
            dls dls2 = (dls)iterator.next();
            if (!(dls2.Vn < this.aye)) continue;
            lfc lfc2 = this.er(dls2.bp);
            if (lfc2 == null) {
                iterator.remove();
                continue;
            }
            if (this.dzb) {
                this.v(lfc2.bu, dls2.bp);
                dls2.Vn = this.aye + this.bsP.EffectDuration;
                continue;
            }
            iterator.remove();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 9219: {
                this.a((aw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(aw aw2) {
        if (aw2.bt <= 0) {
            dkh.c(5, "SFAreaDurationEffectFO", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (aw2.TargetObjectGUID == null) {
            dkh.c(5, "SFAreaDurationEffectFO", "handleFunctionCompletionResultMessage() TargetObjectGUID is null.");
            return;
        }
        if (!aw2.bs) {
            lfc lfc2 = this.kX(aw2.bu);
            if (lfc2 == null) {
                dkh.c(5, "SFAreaDurationEffectFO", "handleFunctionCompletionResultMessage() No sensoredobjectinfo is mapped to messagetag " + aw2.bu);
                return;
            } else {
                this.es(lfc2.bp);
            }
            return;
        }
        if (this.InfiniteDuration) {
            assert (this.juz == null);
            lfc lfc3 = this.kX(aw2.bu);
            if (lfc3 == null) return;
        }
        if (!this.juz.containsKey(aw2.TargetObjectGUID)) return;
        this.juz.remove(aw2.TargetObjectGUID);
    }

    @Override
    protected void a(afs afs2) {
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
        lfc lfc2 = this.kX(afs2.bu);
        if (lfc2 == null) {
            dkh.c(5, "SFAreaDurationEffectFO", "handleFunctionObjectDataMessage() No sensoredobjectinfo mapped to messagetag " + afs2.bu);
            return;
        }
        assert (lfc2.kWP);
        assert (lfc2.aau == null);
        lfc2.kWP = false;
        lfc2.aau = afs2.apV;
        lfc2.apW = afs2.apW;
        if (!lfc2.aat) {
            this.a(lfc2.aau, lfc2.apW);
            this.es(lfc2.bp);
        }
    }

    @Override
    protected final void aec() {
        assert (this.InfiniteDuration);
        assert (this.abQ() == -2.0);
        this.dzb = false;
        if (this.ab == null) {
            return;
        }
        this.abU();
        this.ab = null;
        if (this.abS().isEmpty()) {
            return;
        }
        Iterator iterator = this.abS().values().iterator();
        while (iterator.hasNext()) {
            lfc lfc2 = (lfc)iterator.next();
            lfc2.aat = false;
            if (lfc2.kWP) continue;
            assert (lfc2.aau != null);
            assert (lfc2.apW != null);
            this.a(lfc2.aau, lfc2.apW);
            iterator.remove();
        }
    }

    @Override
    protected void b(int n2, int n3, SFGUID sFGUID, SFGUID sFGUID2) {
        super.b(n2, n3, sFGUID, sFGUID2);
        if (n3 != 9227) {
            dkh.c(5, "SFAreaDurationEffectFO", "handleSendingErrorMessage() Invalid failedmessagetype provided: " + n3);
            return;
        }
        assert (sFGUID.equals(this.GUID));
        lfc lfc2 = this.er(sFGUID2);
        if (lfc2 != null) {
            this.es(sFGUID2);
        }
        if (!this.InfiniteDuration && this.juz.containsKey(sFGUID2)) {
            this.juz.remove(sFGUID2);
        }
    }

    @Override
    protected void a(lfc lfc2) {
        assert (lfc2 != null);
        if (this.InfiniteDuration) {
            lfc2.kWP = true;
            lfc2.bu = this.jV++;
        } else {
            dls dls2 = (dls)this.juz.get(lfc2.bp);
            if (dls2 != null) {
                return;
            }
            dls2 = new dls(this, null);
            dls2.bp = lfc2.bp;
            dls2.Vn = this.aye + this.bsP.EffectDuration;
            this.juz.put(dls2.bp, dls2);
        }
        this.v(lfc2.bu, lfc2.bp);
    }

    @Override
    protected void a(lfc lfc2, Iterator iterator) {
        assert (lfc2 != null);
        if (lfc2.kWP) {
            assert (lfc2.aau == null);
            assert (lfc2.apW == null);
        } else {
            if (this.InfiniteDuration) {
                this.a(lfc2.aau, lfc2.apW);
            }
            if (iterator != null) {
                iterator.remove();
            }
        }
    }

    @Override
    protected final void abT() {
        if (this.bsP.Cq()) {
            this.a(this.bsP, false);
        }
        this.dzb = false;
    }

    private void v(int n2, SFGUID sFGUID) {
        assert (sFGUID != null);
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        if (this.InfiniteDuration) {
            gsx2.aYS |= 2;
            gsx2.aYS |= 8;
            gsx2.bu = n2;
        }
        SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes = this.bsP.bjk();
        if (Xl.isDescendant(this.bsP.IY, arc.aSL)) {
            sFSkillConstants$HitLocationTypes = SFSkillConstants$HitLocationTypes.NO_HIT;
        }
        gsx2.bt = this.bsP.cOw;
        gsx2.SourceObjectGUID = this.bsP.SourceObjectGUID;
        gsx2.TargetObjectGUID = sFGUID;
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
        gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
        if (this.InfiniteDuration) {
            gsx2.aYS |= 2;
            gsx2.aYS |= 8;
            gsx2.bu = n2;
        }
        gsx2.bt = this.bsP.cOw;
        gsx2.SourceObjectGUID = this.bsP.SourceObjectGUID;
        gsx2.TargetObjectGUID = sFGUID;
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

    private void a(SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        hgs hgs2 = (hgs)this.MessageDelegator.a(5379, this.GUID, sFGUID);
        hgs2.hXf = true;
        hgs2.apW = sFGUIDArray;
        this.MessageDelegator.w(hgs2);
    }
}

