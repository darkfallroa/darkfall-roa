// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillXPChangeTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.movement.SFMovementDurationSkill;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class djq
extends SFActiveSkill {
    protected boolean xfo = false;
    private SFSkillConstants$SkillXPChangeTypes xfp = SFSkillConstants$SkillXPChangeTypes.NO_XP_CHANGE;
    private boolean xfq = false;

    public final void aaa(SFSkillConstants$SkillXPChangeTypes sFSkillConstants$SkillXPChangeTypes) {
        assert (sFSkillConstants$SkillXPChangeTypes != null);
        assert (this.xfp == SFSkillConstants$SkillXPChangeTypes.NO_XP_CHANGE) : this.xfp;
        this.xfp = sFSkillConstants$SkillXPChangeTypes;
    }

    public final float iui() {
        assert (this.rcs != null);
        assert (this.rcs instanceof djf);
        return this.imh().afa(this);
    }

    public final float alz(float f) {
        assert (this.rcs != null);
        assert (this.rcs instanceof djf);
        return this.imh().aab(this, f);
    }

    @Override
    public final boolean inb() {
        assert (this.ilr() != null);
        switch (this.ilr()) {
            case CHARGING: 
            case AWAITING_STOP_MESSAGE: 
            case PRE_ATTACK: 
            case PERFORMING: {
                return true;
            }
            case POST_ATTACK: {
                return true;
            }
        }
        return false;
    }

    @Override
    public void bft(float f) {
        float f2 = this.ioo();
        this.aku(f);
        if (Math.floor(f2 * 10.0f) == Math.floor(this.ioo() * 10.0f)) {
            return;
        }
        hem hem2 = (hem)this.MessageDelegator.aap(12048, this.GUID, net.boyy);
        hem2.afnn = 1;
        hem2.SkillLevel = this.ioo();
        this.MessageDelegator.abc(hem2);
    }

    public final void ama(float f) {
        this.aai(f, false);
    }

    public final void aai(float f, boolean bl) {
        assert (this.rcs != null);
        assert (this.rcs instanceof djf);
        if (bl) {
            if (f > 100.0f) {
                f = 100.0f;
            }
            if (f > this.iop()) {
                this.bep(f);
            }
        } else {
            if (this.iox() && f >= this.iop()) {
                return;
            }
            if (f > this.iop()) {
                f = this.iop();
            }
        }
        float f2 = this.ioo();
        this.aku(f);
        ((djf)this.rcs).cad(this.aod());
        if (this.imh().aaz(f2, this.ioo())) {
            hem hem2 = (hem)this.MessageDelegator.aap(12048, this.GUID, net.boyy);
            hem2.afnn = 1;
            hem2.SkillLevel = this.ioo();
            this.MessageDelegator.abc(hem2);
        }
        if (this.rcs.isy() instanceof cux) {
            ((cux)this.rcs.isy()).hgq().aac(this);
        }
    }

    public final void iuj() {
        assert (this.rcs != null);
        assert (this.rcs instanceof djf);
        if (!this.xfq) {
            this.xfq = true;
        }
        this.ama(99.9f);
    }

    public int cha() {
        return 0;
    }

    public final void iuk() {
        assert (this.ioy());
        if (this.imk()) {
            this.rcs.aam(this);
        }
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_SKILL_SUCCEEDED);
        if (this.rcs.isy() instanceof cux) {
            ((cux)this.rcs.isy()).hgq().aab(this);
        }
    }

    public final void amb(float f) {
        assert (this.rcs != null);
        assert (this.rcs instanceof djf);
        float f2 = this.cce() + f;
        this.ama(f2);
    }

    public final void aab(int n, boolean bl, boolean bl2) {
        if (n <= 0) {
            nhv.aav(5, "SFServerSkill", "sendSkillStopMessage() SkillSessionID is invalid for " + this.fdv());
        }
        grj grj2 = (grj)this.MessageDelegator.aap(4618, this.GUID, this.imh().ity());
        grj2.SkillType = this.SkillType;
        grj2.hjo = n;
        grj2.ajrz = bl;
        grj2.ajry = true;
        grj2.vuo = bl2;
        this.MessageDelegator.abc(grj2);
    }

    public void are(boolean bl) {
        if (this.ilr() != SFActiveSkill$SkillStates.PERFORMING) {
            nhv.aav(5, "SFServerSkill", "stopPerformingSkill() Skill '" + this.ioq() + "' is not in performing state: " + String.valueOf((Object)this.ilr()));
            return;
        }
        this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
    }

    @Override
    public boolean aab(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.IDLE) {
            return false;
        }
        return sFActiveSkill$SkillStates2 == SFActiveSkill$SkillStates.PRE_ATTACK || sFActiveSkill$SkillStates2 == SFActiveSkill$SkillStates.PERFORMING;
    }

    protected final void iul() {
        boolean bl = true;
        this.xfo = false;
        if (dho.byl(this.SkillType)) {
            bl = false;
            this.xfo = false;
        } else if (dho.bym(this.SkillType)) {
            bl = false;
            this.xfo = true;
        }
        if (bl) {
            this.xfo = this.iup();
        }
    }

    protected final SFGUID bbk(SFGUID sFGUID) {
        assert (this.ioy());
        return net.acu(sFGUID, this.imh().axt());
    }

    @Override
    public void aqv(boolean bl) {
        dnm dnm2 = (dnm)this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        if (dnm2 != null && dnm2.jai() && !dnm2.inn()) {
            assert (dnm2.jaj() != null);
            this.aab(dnm2.jaj(), dnm2.jaf(), false);
            dnm2.jan();
        }
        super.aqv(bl);
    }

    protected final int aab(float[] fArray) {
        assert (fArray != null);
        assert (fArray.length > 0);
        int n = 0;
        float f = fArray[0];
        for (int i = 1; i < fArray.length; ++i) {
            if (!(fArray[i] > f)) continue;
            n = i;
            f = fArray[i];
        }
        return n;
    }

    protected final int aac(float[] fArray) {
        assert (fArray != null);
        assert (fArray.length > 0);
        int n = 0;
        float f = fArray[0];
        for (int i = 1; i < fArray.length; ++i) {
            if (!(fArray[i] < f)) continue;
            n = i;
            f = fArray[i];
        }
        return n;
    }

    protected final SFGUID ium() {
        assert (this.vui != null);
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            int n2;
            aym aym2;
            if (!(this.vui[i] instanceof aym) || (aym2 = (aym)this.vui[i]).cgi() == null || !ResourceTree.aak(n2 = aym2.cgi().getResourceType(), SFResourceConstants.urk, false)) continue;
            return aym2.cgi().fqw()[0].GUID;
        }
        nhv.aav(5, "SFServerSkill", "findToolItemGUID() Could not find tool item for skill '" + this.ioq() + "'");
        return null;
    }

    protected final int iun() {
        if (this.rcs.isy() instanceof cux) {
            return this.imh().axt();
        }
        return 0;
    }

    @Override
    public void aac(grh grh2) {
        super.aac(grh2);
        this.aab(grh2.hjo, true, true);
    }

    @Override
    public void aad(grh grh2) {
        super.aad(grh2);
        this.imh().aad(this);
    }

    @Override
    public void aaa(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates2 == SFActiveSkill$SkillStates.IDLE && kps.adz(this.SkillType, SFSkillConstants.wdh)) {
            this.aab(this.hjo, false, false);
        }
    }

    protected final boolean iuo() {
        if (this instanceof SFMovementDurationSkill) {
            return true;
        }
        return this instanceof dkw;
    }

    protected boolean iup() {
        return true;
    }

    @Override
    public void imm() {
        super.imm();
        this.xfo = false;
        switch (this.xfp) {
            case DOWNGRADE_XP: {
                assert (this.iox()) : this.ioq();
                assert (SFSkillConstants.bxh(this.SkillType)) : this.ioq();
                this.iuj();
                break;
            }
            case GAIN_XP: {
                cux cux2;
                if (kps.adz(this.SkillType, SFSkillConstants.wdl) && this.rcs.isy() instanceof cux && (cux2 = (cux)this.rcs.isy()).haf().jbt() && !SFGamelogicInfo.sbz().adz(this.SkillType, SFSkillConstants.wbn)) break;
                this.iui();
                break;
            }
            case NO_XP_CHANGE: {
                break;
            }
            default: {
                nhv.aav(5, "SFContainerSkill", "resetSkill() Invalid state provided: " + String.valueOf((Object)this.xfp));
                return;
            }
        }
        this.xfp = SFSkillConstants$SkillXPChangeTypes.NO_XP_CHANGE;
    }

    protected final void bbl(SFGUID sFGUID) {
        assert (sFGUID != null);
        fop fop2 = (fop)this.MessageDelegator.aap(9218, this.GUID, sFGUID);
        this.MessageDelegator.abd(fop2);
    }

    protected final void aad(SFActiveSkill$SkillStates sFActiveSkill$SkillStates) {
        switch (sFActiveSkill$SkillStates) {
            case PERFORMING: 
            case IDLE: {
                break;
            }
            default: {
                nhv.aav(5, "SFServerSkill", "sendSkillStateChangeMessage() Message sent while in unhandled state: " + String.valueOf((Object)sFActiveSkill$SkillStates));
                assert (false);
                break;
            }
        }
        gri gri2 = (gri)this.MessageDelegator.aap(4620, this.GUID, this.imh().ity());
        gri2.SkillType = this.SkillType;
        gri2.hjo = this.hjo;
        gri2.ajrx = sFActiveSkill$SkillStates.ordinal();
        gri2.xoo = false;
        this.MessageDelegator.abc(gri2);
    }

    protected final boolean aaa(int n, SFVector3 sFVector3, SFVector3 sFVector32) {
        float f;
        boolean bl;
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        if (sFVector3 == null || sFVector32 == null) {
            nhv.aav(5, "SFServerSkill", "validateUsableDistance() Null position provided. SourcePosition=" + String.valueOf(sFVector3) + " TargetPosition=" + String.valueOf(sFVector32));
            return false;
        }
        float f2 = sFVector3.distanceLength(sFVector32);
        boolean bl2 = bl = f2 <= (f = this.cal(n));
        if (!bl) {
            // empty if block
        }
        return bl;
    }

    private float cal(int n) {
        assert (n > 0);
        dmn dmn2 = (dmn)SFGamelogicInfo.seg().get(n);
        if (dmn2 == null) {
            return 26.0f;
        }
        return dmn2.xov;
    }
}

