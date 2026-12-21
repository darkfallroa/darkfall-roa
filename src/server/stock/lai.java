// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class lai
extends kcf {
    private SFGUID kSQ = null;
    private dmx kSR = null;
    private cev kSS = null;
    private fqj kST = null;

    public lai(drx drx2) {
        super(drx2);
    }

    public SFGUID cjD() {
        return this.kSQ;
    }

    public void my(SFGUID sFGUID) {
        this.kSQ = sFGUID;
    }

    public cev cjE() {
        return this.kSS;
    }

    public fqj cjF() {
        return this.kST;
    }

    public boolean lu(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManagerClient", "canSkillBeStarted() SkillType is invalid.");
            return false;
        }
        loa loa2 = this.Go(n2);
        if (loa2 == null) {
            dkh.c(5, "SFSkillManagerClient", "canSkillBeStarted() Skill '" + Xl.getName(n2) + "' was not found.");
            return false;
        }
        if (!loa2.isEnabled()) {
            return false;
        }
        if (this.Gs(n2)) {
            return false;
        }
        return loa2.coi();
    }

    public boolean lv(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManagerClient", "canSkillBeStopped() SkillType is invalid.");
            return false;
        }
        loa loa2 = this.Go(n2);
        if (loa2 == null) {
            dkh.c(5, "SFSkillManagerClient", "canSkillBeStopped() Skill '" + Xl.getName(n2) + "' was not found.");
            return false;
        }
        if (!loa2.coc()) {
            return false;
        }
        return loa2.coj();
    }

    public boolean lw(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManagerClient", "canSkillBeUpdated() SkillType is invalid.");
            return false;
        }
        loa loa2 = this.Go(n2);
        if (loa2 == null) {
            dkh.c(5, "SFSkillManagerClient", "canSkillBeUpdated() Skill '" + Xl.getName(n2) + "' was not found.");
            return false;
        }
        if (!loa2.isEnabled()) {
            return false;
        }
        return loa2.cok();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.kSR != null) {
            this.kSR.doTick(sFGameTime);
        }
        if (this.kSS != null) {
            this.kSS.doTick(sFGameTime);
        }
        if (this.kST != null) {
            this.kST.doTick(sFGameTime);
        }
    }

    public int asv() {
        return this.kSQ.getNodeID();
    }

    @Override
    public boolean isServerObject() {
        return false;
    }

    @Override
    public final SFGUID c(SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes) {
        if (sFSkillConstants$TargetObjectTypes == null) {
            dkh.c(5, "SFSkillManagerClient", "getTargetObjectGUID() TargetObjectType is null.");
            return null;
        }
        switch (sFSkillConstants$TargetObjectTypes) {
            case TARGETOBJECT_FIRSTPERSON_HANDS: {
                dkh.c(5, "SFSkillManagerClient", "getTargetObjectGUID() TargetObject '" + sFSkillConstants$TargetObjectTypes.name() + "' should not be called this way.");
                return null;
            }
        }
        return super.c(sFSkillConstants$TargetObjectTypes);
    }

    @Override
    public final jei zY(int n2) {
        assert (this.kiY != null);
        assert (this.kiY.bu() != null);
        jei jei2 = len.mB(this.kiY.getGUID());
        assert (jei2 != null);
        return jei2;
    }

    @Override
    public final void a(hhh hhh2) {
        if (hhh2.ConfigType <= 0) {
            dkh.c(5, "SFSkillManagerClient", "handleSkillConfigMessage() ConfigType is invalid.");
            return;
        }
        switch (hhh2.ConfigType) {
            case 2: {
                int n2 = hhh2.SkillType;
                boolean bl2 = false;
                while (n2 > 0) {
                    efc efc2 = (efc)this.bWS().get(n2);
                    if (efc2 != null) {
                        if (!bl2) {
                            this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new lns("SkillExtensions for skill '" + arc.eY(hhh2.SkillType) + "':"));
                        }
                        bl2 = true;
                        StringBuilder stringBuilder = new StringBuilder("Skill '");
                        stringBuilder.append(arc.eY(n2));
                        stringBuilder.append("': [");
                        int n3 = efc2.fil.length;
                        for (int i2 = 0; i2 < n3; ++i2) {
                            if (i2 > 0) {
                                stringBuilder.append(", ");
                            }
                            stringBuilder.append(efc2.fil[i2].name());
                        }
                        stringBuilder.append("]");
                        this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new lns(stringBuilder.toString()));
                    }
                    n2 = Xl.ph(n2);
                }
                if (bl2) break;
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new lns("Skill '" + arc.eY(hhh2.SkillType) + "' has no skillextensions."));
                break;
            }
            case 10: {
                if (hhh2.SkillType < 0) {
                    dkh.c(5, "SFSkillManagerClient", "handleSkillConfigMessage(SET_SYNCHRONIZED_STATE_CHANGE_VALUE) SkillType is invalid.");
                    return;
                }
                if (hhh2.hXI < 0.0f) {
                    dkh.c(5, "SFSkillManagerClient", "handleSkillConfigMessage() SynchronizedStateChangeValue is invalid.");
                    return;
                }
                evf evf2 = (evf)this.jm(hhh2.SkillType);
                if (evf2 == null) {
                    dkh.c(5, "SFSkillManagerClient", "handleSkillConfigMessage() Player " + this.kiY.getGUID() + " does not contains skill '" + Xl.getName(hhh2.SkillType) + "'");
                    return;
                }
                enh enh2 = evf2.aIF();
                if (enh2 == null) {
                    dkh.c(5, "SFSkillManagerClient", "handleSkillConfigMessage() Skill '" + evf2.getName() + "' has no synchronizedobjectgroup.");
                    return;
                }
                arq arq2 = enh2.aEX();
                if (arq2 == null) {
                    dkh.c(5, "SFSkillManagerClient", "handleSkillConfigMessage() Skill '" + evf2.getName() + "' has no synchronizedstatechange.");
                    return;
                }
                arq2.iR(hhh2.hXI);
                break;
            }
            default: {
                super.a(hhh2);
            }
        }
    }

    public final void a(jaw jaw2) {
        if (jaw2.SkillType <= 0) {
            dkh.c(5, "SFSkillManagerClient", "handleSkillRestartMessage() SkillType is invalid.");
            return;
        }
        if (this.kSS == null) {
            dkh.c(5, "SFSkillManagerClient", "handleSkillRestartMessage() SkillRestartManager is null.");
            return;
        }
        if (jaw2.dBD > 0) {
            this.kSS.k(jaw2.SkillType, jaw2.dBD, jaw2.dBE);
        } else {
            this.kSS.lh(jaw2.SkillType);
        }
    }

    public final void a(gml gml2) {
        if (this.kSR == null) {
            dkh.c(5, "SFSkillManagerClient", "handleSkillSheatheAndStartMessage() SkillAutoSheatheManager is null.");
            return;
        }
        if (gml2.ewx == null) {
            dkh.c(5, "SFSkillManagerClient", "handleSkillSheatheAndStartMessage() Message.SkillStartMessage is null.");
            return;
        }
        this.kSR.b(gml2.ewx);
    }

    public final boolean lx(int n2) {
        return this.Gt(n2);
    }

    public void br(kor kor2) {
        int n2 = kor2.gQ();
        if (n2 == arc.aTF) {
            this.kiY.atS();
        } else if (n2 == arc.aTU) {
            this.kiY.atS();
        } else if (n2 == arc.aTV) {
            this.kiY.atS();
        } else if (n2 == arc.aTW) {
            this.kiY.atS();
        } else if (n2 == arc.aTd) {
            this.kiY.atS();
        } else if (n2 == arc.aTi) {
            this.kiY.atS();
        } else if (n2 == arc.aTk) {
            this.kiY.atS();
        } else if (n2 == arc.aTl) {
            this.kiY.atS();
        } else if (n2 == arc.aTo) {
            this.kiY.atS();
        } else if (n2 == arc.aTp) {
            this.kiY.atS();
        } else if (n2 == arc.aTu) {
            this.kiY.atS();
        } else if (n2 == arc.aTx) {
            this.kiY.atS();
        } else if (n2 == arc.aTJ) {
            this.cjH();
        } else if (n2 == arc.aTS) {
            this.cjH();
        }
    }

    @Override
    public final void bWO() {
        super.bWO();
        if (this.kiY.eS()) {
            if (!this.kiY.KL()) {
                this.kSR = new dmx(this);
            }
            this.kSS = new cev(this);
            this.kST = new fqj(this, this.kiY.getMessageDelegator().yx());
            this.cjG();
        }
    }

    public final void IF(int n2) {
        assert (this.kiY != null);
        assert (this.kiY.isInitialized());
        this.a(SFPhysicalObject$Aspects.ASPECT_SKILLS);
    }

    public final void IG(int n2) {
        assert (this.kiY != null);
        assert (this.kiY.isInitialized());
        this.a(SFPhysicalObject$Aspects.ASPECT_SKILLS);
    }

    public void a(cyu cyu2, float f2) {
        assert (this.kiY != null);
        assert (this.kiY.isInitialized());
        assert (cyu2.alX() == SFSkillConstants$TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS);
        if (this.kiY instanceof dll) {
            this.kiY.iH().a(cyu2, f2);
        }
    }

    public void b(cyu cyu2) {
        assert (this.kiY != null);
        assert (this.kiY.isInitialized());
        assert (cyu2.alX() == SFSkillConstants$TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS);
        if (this.kiY instanceof dll) {
            this.kiY.iH().b(cyu2);
        }
    }

    @Override
    protected final SFGUID boA() {
        return bvd.cXO;
    }

    @Override
    protected void a(hoz hoz2) {
        assert (hoz2 != null);
        if (hoz2 instanceof hkq) assert (((hkq)hoz2).emb != SFSkillConstants$BlockingGroupTypes.BLOCK_ONLY_SELF);
        bxn bxn2 = this.kiY.aqJ();
        if (bxn2 == null || !this.kiY.isInitialized()) {
            return;
        }
        for (kor kor2 : this.bWP().values()) {
            big big2;
            if (kor2 instanceof aml || !(big2 = (big)Xl.pi(kor2.gQ())).Nl() || !hoz2.kU(kor2.gQ())) continue;
            hoz hoz3 = this.a(hoz2, kor2.gQ());
            if (hoz3 == null) {
                bxn2.b(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, kor2.getGUID(), hoz2.anS, hoz2.mM);
                continue;
            }
            if (hoz3.btN() || !(hoz2.mM > hoz3.mM)) continue;
            bxn2.a(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, kor2.getGUID(), hoz3.mM);
            bxn2.b(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, kor2.getGUID(), hoz2.anS, hoz2.mM);
        }
    }

    @Override
    protected void b(hoz hoz2) {
        assert (hoz2 != null);
        bxn bxn2 = this.kiY.aqJ();
        if (bxn2 == null) {
            return;
        }
        for (kor kor2 : this.bWP().values()) {
            big big2;
            if (kor2 instanceof aml || !(big2 = (big)Xl.pi(kor2.gQ())).Nl() || !hoz2.kU(kor2.gQ())) continue;
            hoz hoz3 = this.a(hoz2, kor2.gQ());
            if (hoz3 == null) {
                bxn2.a(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, kor2.getGUID(), hoz2.mM);
                continue;
            }
            if (hoz3.mM == hoz2.mM) continue;
            bxn2.a(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, kor2.getGUID(), hoz2.mM);
            bxn2.b(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, kor2.getGUID(), hoz3.anS, hoz3.mM);
        }
    }

    @Override
    protected final void bp(kor kor2) {
        this.br(kor2);
        this.b(kor2, true);
    }

    private void b(kor kor2, boolean bl2) {
        assert (kor2 != null);
        assert (this.kiY.isInitialized());
        if (this.kiW.isEmpty()) {
            return;
        }
        if (kor2 instanceof aml) {
            return;
        }
        big big2 = (big)Xl.pi(kor2.gQ());
        if (!big2.Nl()) {
            return;
        }
        bxn bxn2 = this.kiY.aqJ();
        assert (bxn2 != null);
        hoz hoz2 = null;
        int n2 = this.kiW.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            hoz hoz3 = (hoz)this.kiW.get(i2);
            if (!hoz3.kU(kor2.gQ()) || hoz2 != null && !(hoz2.mM < hoz3.mM)) continue;
            hoz2 = hoz3;
        }
        if (hoz2 == null) {
            return;
        }
        if (bl2) {
            bxn2.a(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, kor2.getGUID(), hoz2.anS, hoz2.mM);
        } else {
            bxn2.b(SFSkillConstants$ProgressTypes.PROGRESS_SKILL_RESTART, kor2.getGUID(), hoz2.anS, hoz2.mM);
        }
    }

    private void cjG() {
        for (kor kor2 : this.bWP().values()) {
            if (kor2 instanceof aml) continue;
            this.b(kor2, false);
        }
    }

    private void cjH() {
        hiv hiv2 = (hiv)this.kiY.getMessageDelegator().aKm().bkz().br(bvd.cWV);
        hiv2.bqS();
    }
}

