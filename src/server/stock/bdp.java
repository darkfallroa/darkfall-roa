// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bdp
extends ido
implements lct {
    private lmk clH = null;
    private hlh clI = null;
    private daq clJ = null;
    private emw clK = null;
    private SFGUID clL = null;
    private SFGUID aEO = null;
    private mq clM;

    public bdp() {
        super(true);
    }

    public void a(daq daq2) {
        this.clJ = daq2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        bud bud2;
        super.doTick(sFGameTime);
        this.clI.doTick(sFGameTime);
        if (this.clJ.amZ() && this.clK == null && this.bu().isReadyToRun()) {
            this.clL = bvd.i(this.GUID, this.clJ.kP().getNodeID());
            this.clK = new emw(this);
            this.clK.setGUID(this.MessageDelegator.DT());
            if (this.clJ.ana() > 0.0f) {
                this.clK.ft(this.clJ.ana());
            }
            if (this.clJ.anb() > 0.0f) {
                this.clK.setRadius(this.clJ.anb());
            }
            this.MessageDelegator.a(this.clK);
        }
        if (this.clM != null && this.bu() != null && this.bu() instanceof bud && (bud2 = (bud)this.bu()).WP() != null) {
            bud2.WP().g(this.clM);
        }
        this.clM = null;
    }

    @Override
    public final gsz iC() {
        return this.clI;
    }

    @Override
    public void a(efr efr2) {
        if (this.clJ == null) {
            dkh.c(5, "SFWildlifeObjectServer", "handleFloatAttributeBelowMin() WildlifeObject " + this.GUID + " does not have a sessionobject.");
            return;
        }
        if (efr2.getType() == 352) {
            if (!this.atE()) {
                return;
            }
            this.JN();
        } else {
            super.a(efr2);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.clI = new hlh(this);
        this.clI.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.clI);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caF()) {
            case 16640: {
                if (this.clH == null) {
                    dkh.c(5, "SFWildlifeObjectServer", "receiveMessage() CommandManager is null.");
                    return;
                }
                this.clH.a((dfi)sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.caC()) {
            case 4354: {
                this.a((dzr)sFMessageBase);
                break;
            }
            case 4357: {
                this.a((idt)sFMessageBase);
                break;
            }
            case 20483: {
                this.a((exx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.clH != null) {
            this.MessageDelegator.bv(this.clH.getGUID());
        }
        this.MessageDelegator.bv(this.clI.getGUID());
        if (this.clK != null) {
            this.clK.aER();
            this.clK = null;
        }
    }

    @Override
    protected void a(cqi cqi2) {
        if (this.aLj != 1) {
            return;
        }
        if (cqi2.dTp) {
            this.BJ(cqi2.UL);
        } else {
            this.bBG();
        }
    }

    private void a(dou dou2) {
        this.vx(dou2.exZ);
    }

    @Override
    protected void a(yd yd2) {
        if (yd2.caC() == 13334) {
            this.a((dou)yd2);
            return;
        }
        SFGUID sFGUID = bvd.i(this.GUID, this.clJ.kP().getNodeID());
        yd2.l(this.GUID);
        yd2.hD(sFGUID);
        this.MessageDelegator.w(yd2);
    }

    private void a(exx exx2) {
        bud bud2;
        if (exx2.aQa == null) {
            dkh.c(5, "SFWildlifeObjectServer", "handleMovementObjectMessage() PositionalData is null.");
            return;
        }
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (this.bu() == null) {
            dkh.c(5, "SFWildlifeObjectServer", "handleMovementObjectMessage() MeshObject is null.");
            return;
        }
        this.k(exx2.aQa);
        SFVector3 sFVector3 = exx2.aQa.jH();
        jei jei2 = exx2.aQa.jJ();
        if (this.clM != null) {
            this.clM = null;
        }
        if (this.bu() instanceof bud && (bud2 = (bud)this.bu()).WP() != null) {
            this.clM = exx2.aQa;
        }
        this.bu().Q(sFVector3);
        this.bu().m(jei2);
    }

    private void a(dzr dzr2) {
        assert (this.aEO == null);
        if (dzr2.dt == null) {
            dkh.c(5, "SFWildlifeObjectServer", "handleTimerCreateResponse() TimerGUID is null. LifeModeTimer could not be created.");
            this.JM();
            return;
        }
        this.aEO = dzr2.dt;
    }

    private void a(idt idt2) {
        SFGUID sFGUID = idt2.dt;
        if (sFGUID == null) {
            dkh.c(5, "SFWildlifeObjectServer", "handleTimerTimeoutMessage() TimerGUID is null.");
            return;
        }
        if (!sFGUID.equals(this.aEO)) {
            dkh.c(5, "SFWildlifeObjectServer", "handleTimerTimeoutMessage() TimerGUID is not equal to LifeModeTimerGUID.");
            dkh.c(5, "SFWildlifeObjectServer", "handleTimerTimeoutMessage() TimerGUID=" + sFGUID + " LifeModeTimerGUID=" + this.aEO);
            return;
        }
        this.aEO = null;
        this.JM();
    }

    private void JM() {
        assert (this.aLj == 3);
        this.BI(4);
        this.clJ.anc();
    }

    private void JN() {
        assert (this.aLj == 1);
        assert (this.aEO == null);
        kcj kcj2 = this.clI.bjm();
        if (kcj2 == null) {
            dkh.c(5, "SFWildlifeObjectServer", "handleWildlifeObjectDying() LastEventOccured is null.");
            dkh.c(5, "SFWildlifeObjectServer", "handleWildlifeObjectDying() Either a bug or someone changed the health through a chatcommand.");
        } else if (kcj2 instanceof fsm) {
            fsm fsm2 = (fsm)kcj2;
            this.clI.a(5, fsm2);
        } else {
            this.clI.c(5, kcj2.IW, kcj2.NG);
        }
        this.BI(3);
        float f2 = 3.5f;
        if (f2 == 0.0f) {
            dkh.c(5, "SFWildlifeObjectServer", "handleWildlifeObjectDying() DeathAnimationTimerLength is invalid.");
            this.JM();
            return;
        }
        this.cb(f2);
        this.clJ.ane();
    }

    private void cb(float f2) {
        assert (this.ServerObject);
        assert (f2 > 0.0f);
        bbw bbw2 = (bbw)this.MessageDelegator.a(4353, this.GUID, this.MessageDelegator.getGUID());
        bbw2.bwt = 1;
        bbw2.bT = this.GUID;
        bbw2.StartTime = 0.0;
        bbw2.mN = f2;
        this.MessageDelegator.w(bbw2);
    }

    public void b(SFGUID sFGUID, SFVector3 sFVector3) {
        assert (this.clL != null);
        assert (sFGUID != null);
        assert (sFVector3 != null);
        jen jen2 = (jen)this.MessageDelegator.a(13333, this.GUID, this.clL);
        jen2.jxl = true;
        jen2.bp = sFGUID;
        jen2.Position = sFVector3;
        this.MessageDelegator.w(jen2);
    }

    public void cH(SFGUID sFGUID) {
        assert (this.clL != null);
        assert (sFGUID != null);
        jen jen2 = (jen)this.MessageDelegator.a(13333, this.GUID, this.clL);
        jen2.jxl = false;
        jen2.bp = sFGUID;
        this.MessageDelegator.w(jen2);
    }
}

