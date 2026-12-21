// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.client.duration;

import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.client.duration.SFDurationSkillClient$PerformingStates;
import spenefett.gamelogic.framework.object.skill.util.SFSkillTimer;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class SFDurationSkillClient
extends dhs
implements cgj {
    private dmo[] wzl = null;
    private double wzm = 0.0;
    private boolean wzn = false;

    public dmo[] irh() {
        return this.wzl;
    }

    public void aaa(dmo[] dmoArray) {
        this.wzl = dmoArray;
        if (this.wzl != null) {
            int n = this.wzl.length;
            for (int i = 0; i < n; ++i) {
                this.wzl[i].aao(this);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ilr() != SFActiveSkill$SkillStates.PERFORMING) {
            return;
        }
        if (this.vun) {
            return;
        }
        SFSkillTimer sFSkillTimer = this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        if (sFSkillTimer == null) {
            return;
        }
        if (this.wzm == 0.0) {
            this.wzm = sFGameTime.TotalTime;
        } else if (sFGameTime.TotalTime >= this.wzm + 0.1) {
            assert (sFSkillTimer.jai());
            assert (sFSkillTimer.jaj() != null);
            this.wzm = sFGameTime.TotalTime;
            if (!this.inr()) {
                this.iri();
                this.aab(sFSkillTimer.jaj(), sFSkillTimer.jaf(), false);
                sFSkillTimer.jan();
                this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
            }
        }
        if (this.wzn) {
            this.irl();
            this.iro();
        }
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 24: {
                return this.inp();
            }
        }
        return super.bwk(n);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 1024: {
                if (this.wzl == null) {
                    nhv.aav(5, "SFDurationSkillClient", "receiveResponse() No performingobject to handle objectresponse.");
                    return;
                }
                int n = this.wzl.length;
                for (int i = 0; i < n; ++i) {
                    if (this.wzl[i].izg() != SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_GET_UNSTUCK || sFResponseBase.agn == 0) continue;
                    nhv.aav(5, "SFDurationSkillClient", "receiveResponse() ObjectStuckRequest failed.");
                }
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        SFDurationSkillClient sFDurationSkillClient = (SFDurationSkillClient)dhf2;
        if (this.wzl != null) {
            dmo[] dmoArray = new dmo[this.wzl.length];
            int n = this.wzl.length;
            for (int i = 0; i < n; ++i) {
                dmoArray[i] = this.wzl[i].izi();
            }
            sFDurationSkillClient.aaa(dmoArray);
        }
    }

    protected void aaa(SFDurationSkillClient$PerformingStates sFDurationSkillClient$PerformingStates) {
        if (sFDurationSkillClient$PerformingStates == SFDurationSkillClient$PerformingStates.FIRST_TIME || sFDurationSkillClient$PerformingStates == SFDurationSkillClient$PerformingStates.NTH_TIME || sFDurationSkillClient$PerformingStates == SFDurationSkillClient$PerformingStates.LAST_TIME) {
            // empty if block
        }
    }

    @Override
    public void aqv(boolean bl) {
        Object object;
        this.aab(SFActiveSkill$SkillStates.PERFORMING);
        if (!this.inr()) {
            this.iri();
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
            return;
        }
        if (this.aod() == SFSkillConstants.wee || this.aod() == SFSkillConstants.wef) {
            if (this.ioi().isz() instanceof cuv && (object = ((cuv)this.ioi().isy()).hfv()) != null && (((dgg)object).ijz() || ((dgg)object).ijy() || ((dgg)object).ika())) {
                euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SKILL_CANNOT_TELEPORT_WHILE_TRADING);
                euj2.agbe = null;
                this.MessageDelegator.abd(euj2);
                this.ing();
                this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
                return;
            }
        } else if (this.aod() == SFSkillConstants.weg && this.ioi().isz() instanceof cuv && (object = ((cuv)this.ioi().isy()).hfv()) != null && (((dgg)object).ijz() || ((dgg)object).ijy() || ((dgg)object).ika())) {
            euj euj3 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
            euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_SKILL_CANNOT_MARK_TELEPORT_RUNE_WHILE_TRADING);
            euj3.agbe = null;
            this.MessageDelegator.abd(euj3);
            this.ing();
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
            return;
        }
        if ((object = this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING)) != null) {
            assert (!((SFSkillTimer)object).jai());
            assert (((SFSkillTimer)object).jaj() == null);
            double d = this.inp();
            if (SFGamelogicInfo.sbz().adz(this.aod(), SFSkillConstants.wdc) || this.aod() == SFSkillConstants.wdp) {
                d *= (double)(this.vul.xeq + 1);
            }
            if (((SFSkillTimer)object).jam()) {
                ((SFSkillTimer)object).afh(d);
                this.aab(((SFSkillTimer)object).jaf(), d, 0);
                this.aab(SFDurationSkillClient$PerformingStates.FIRST_TIME);
            } else {
                ((SFSkillTimer)object).afh(d);
                this.aab(((SFSkillTimer)object).jaf(), d, ((SFSkillTimer)object).jah());
                this.aab(SFDurationSkillClient$PerformingStates.FIRST_TIME);
            }
            this.irj();
        } else {
            this.imp();
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, bl);
        }
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
    }

    @Override
    public final void aqw(boolean bl) {
        this.irk();
        this.irn();
        if (this.ino()) {
            this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, true);
            SFSkillTimer sFSkillTimer = this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
            if (sFSkillTimer.jai()) {
                assert (sFSkillTimer.jaj() != null);
                this.aab(sFSkillTimer.jaj(), sFSkillTimer.jaf(), false);
                sFSkillTimer.jan();
            }
        } else {
            this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, false);
        }
        super.aqw(bl);
    }

    protected final void iri() {
        axn axn2 = this.inw();
        if (axn2 == null) {
            nhv.aav(5, "SFDurationSkillClient", "handleBreakableConstraintsBroken() Could not find an unsatisfied constraint.");
            return;
        }
        if (SFConstraintConstants$ConstraintTypes.isPreventPerformingStateCheck(axn2.cej())) {
            nhv.aav(5, "SFDurationSkillClient", "handleBreakableConstraintsBroken() Unsatisfied constraint: " + String.valueOf(axn2));
            return;
        }
        grk grk2 = (grk)this.MessageDelegator.aap(4625, this.GUID, this.img().itt());
        grk2.SkillType = this.SkillType;
        grk2.hjo = this.hjo;
        grk2.ajsa = true;
        this.MessageDelegator.abc(grk2);
    }

    @Override
    public void ing() {
        SFSkillTimer sFSkillTimer = this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        if (sFSkillTimer != null) {
            if (sFSkillTimer.jai()) {
                if (sFSkillTimer.jaj() != null) {
                    this.aab(sFSkillTimer.jaj(), sFSkillTimer.jaf(), false);
                    sFSkillTimer.jan();
                    this.aab(SFDurationSkillClient$PerformingStates.LAST_TIME);
                } else {
                    nhv.aav(5, "SFDurationSkillClient", "handleSkillStoppedPerforming() Stopping skill '" + this.ioq() + "' but missing performing timerGUID.");
                    nhv.aav(5, "SFDurationSkillClient", "handleSkillStoppedPerforming() " + String.valueOf(sFSkillTimer));
                    sFSkillTimer.jan();
                }
            } else assert (sFSkillTimer.jaj() == null);
        } else {
            nhv.aav(5, "SFDurationSkillClient", "handleSkillStoppedPerforming() Could not find a performing timer in skill '" + this.ioq() + "'");
            assert (false);
        }
        super.ing();
    }

    @Override
    public final void aaa(hbt hbt2) {
        if (hbt2.evk == null) {
            nhv.aav(5, "SFDurationSkillClient", "handleTimerTimeoutMessage() TimerGUID is null in state '" + this.ink() + "'");
            return;
        }
        if (this.ilr() == SFActiveSkill$SkillStates.PERFORMING) {
            SFSkillTimer sFSkillTimer = this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING, hbt2.evk);
            if (sFSkillTimer == null) {
                nhv.aav(5, "SFDurationSkillClient", "handleTimerTimeoutMessage() No performing skilltimer found.");
                return;
            }
            if (sFSkillTimer.jaf() == 4) {
                if (hbt2.aawt == sFSkillTimer.jah() + 1) {
                    sFSkillTimer.jan();
                    if (this.inr()) {
                        this.aab(SFDurationSkillClient$PerformingStates.LAST_TIME);
                    } else {
                        this.iri();
                    }
                    this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
                } else {
                    this.aab(SFDurationSkillClient$PerformingStates.NTH_TIME);
                }
            } else if (sFSkillTimer.jam()) {
                this.aab(SFDurationSkillClient$PerformingStates.NTH_TIME);
            } else {
                nhv.aav(5, "SFDurationSkillClient", "handleTimerTimeoutMessage() Skill '" + this.ioq() + "' has invalid performing timertype: " + sFSkillTimer.jaf());
                assert (false);
            }
        } else {
            super.aaa(hbt2);
        }
    }

    @Override
    public void imm() {
        super.imm();
        this.wzm = 0.0;
        this.wzn = false;
    }

    private void aab(SFDurationSkillClient$PerformingStates sFDurationSkillClient$PerformingStates) {
        this.aaa(sFDurationSkillClient$PerformingStates);
        if (sFDurationSkillClient$PerformingStates == SFDurationSkillClient$PerformingStates.FIRST_TIME) {
            this.wzn = true;
        } else if (sFDurationSkillClient$PerformingStates == SFDurationSkillClient$PerformingStates.LAST_TIME) {
            this.wzn = false;
        }
    }

    private void irj() {
        if (this.wzl == null) {
            return;
        }
        int n = this.wzl.length;
        for (int i = 0; i < n; ++i) {
            this.wzl[i].izk();
        }
    }

    private void irk() {
        if (this.wzl == null) {
            return;
        }
        int n = this.wzl.length;
        for (int i = 0; i < n; ++i) {
            this.wzl[i].inh();
        }
    }

    private void irl() {
        if (this.wzl == null) {
            return;
        }
        int n = this.wzl.length;
        for (int i = 0; i < n; ++i) {
            this.wzl[i].bgf();
        }
    }

    private void irm() {
        if (this.vui == null) {
            return;
        }
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            if (!(this.vui[i] instanceof ays)) continue;
            if (!this.vui[i].ces()) {
                nhv.aav(5, "SFDurationSkillClient", "startSessionConstraints() Constraint " + i + " is a session constraint but is not a performing constraint.");
                nhv.aav(5, "SFDurationSkillClient", "startSessionConstraints() " + String.valueOf(this.vui[i]));
                continue;
            }
            ((ays)((Object)this.vui[i])).cef();
        }
    }

    private void irn() {
        if (this.vui == null) {
            return;
        }
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            if (!(this.vui[i] instanceof ays) || !this.vui[i].ces()) continue;
            ((ays)((Object)this.vui[i])).ceg();
        }
    }

    private void iro() {
        if (this.vui == null) {
            return;
        }
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            if (!(this.vui[i] instanceof aze) || !this.vui[i].ces()) continue;
            ((aze)((Object)this.vui[i])).bgf();
        }
    }
}

