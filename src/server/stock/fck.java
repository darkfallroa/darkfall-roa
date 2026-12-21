// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class fck
extends epa
implements lau,
lct {
    private fob dEj = null;
    private boolean dzb = false;
    private jic bsP = null;
    private double dze = 0.0;
    private Map dEk = kvs.cgz();

    public fck() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.AREA_TIMED_EFFECT;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            dkh.c(5, "SFAreaTimedEffectFO", "doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9224) {
            dkh.c(5, "SFAreaTimedEffectFO", "doFunction() FunctionMessage is not a SFFunctionAreaEffectMessage.");
            dkh.c(5, "SFAreaTimedEffectFO", "doFunction() FromGUID=" + ayz2.cC() + " Message is: " + ayz2.getClass().getName());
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
        this.dze = this.MessageDelegator.yx().TotalTime + this.bsP.Duration;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime >= this.dze) {
            this.dEj.aER();
            this.dEj = null;
            this.dzb = false;
            if (this.bsP.Cq()) {
                this.a(this.bsP, true);
            }
            this.aAC();
            return;
        }
        if (!this.dzb) {
            return;
        }
        if (this.dEk.isEmpty()) {
            return;
        }
        for (zn zn2 : this.dEk.values()) {
            if (zn2.Vn > sFGameTime.TotalTime) continue;
            this.a(zn2);
        }
    }

    private void a(zn zn2) {
        assert (zn2 != null);
        SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes = this.bsP.bjk();
        if (Xl.isDescendant(this.bsP.IY, arc.aSL)) {
            sFSkillConstants$HitLocationTypes = SFSkillConstants$HitLocationTypes.NO_HIT;
        }
        float f2 = SFVector3.distance(this.bsP.Position, zn2.Position);
        zn2.Vn = this.MessageDelegator.yx().TotalTime + this.bsP.EffectDuration;
        gsx gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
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
        gsx2 = (gsx)this.MessageDelegator.a(9227, this.GUID, this.MessageDelegator.getGUID());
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

    @Override
    public void c(zn zn2) {
        zn zn3 = (zn)this.dEk.get(zn2.bp);
        if (zn3 != null) {
            dkh.c(5, "SFAreaTimedEffectFO", "notifyObjectEnteredArea() Object already exists. Existing: " + zn3);
            dkh.c(5, "SFAreaTimedEffectFO", "notifyObjectEnteredArea() New: " + zn2);
            assert (false);
            return;
        }
        this.dEk.put(zn2.bp, zn2);
        this.a(zn2);
    }

    @Override
    public void ey(SFGUID sFGUID) {
        zn zn2 = (zn)this.dEk.remove(sFGUID);
        if (zn2 == null) {
            return;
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

