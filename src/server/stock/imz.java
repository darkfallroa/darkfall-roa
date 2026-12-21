// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class imz
extends iwl {
    private cat aEK = new cat(this);
    private final aic iYb = new aic(this);
    private fba aEM = new fba();
    private fcn cmG = new fcn();
    private arw aEN = null;
    private SFGUID aEO = null;
    private boolean aEP = false;
    private boolean aEQ = false;

    public imz() {
        super(true);
    }

    @Override
    public final cat yf() {
        return this.aEK;
    }

    @Override
    public final lmp eQ() {
        return this.iYb;
    }

    public final aic bGF() {
        return this.iYb;
    }

    @Override
    public final exn eR() {
        return this.aEM;
    }

    @Override
    public final void a(exn exn2) {
        this.aEM = (fba)exn2;
    }

    @Override
    public final ked ED() {
        return this.cmG;
    }

    @Override
    public final void a(ked ked2) {
        this.cmG = (fcn)ked2;
    }

    @Override
    public final arw yg() {
        return this.aEN;
    }

    @Override
    public final void a(arw arw2) {
        this.aEN = arw2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.aEK != null) {
            this.aEK.doTick(sFGameTime);
        }
    }

    public final htj bGG() {
        if (this.aEN == null) {
            return null;
        }
        return ((kls)this.aEN).ccC();
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (this.aEM.aKg() == null);
        assert (this.aEM.rK().aKg() == null);
        if (ResourceTree.isDescendant(this.br(), lft.kYb)) {
            this.aEK.R(this.MessageDelegator.yx().TotalTime);
            this.aEK.X(352, 416);
            if (this.aup().jr(384)) {
                this.aEK.X(384, 448);
            }
            if (this.aup().jr(400)) {
                this.aEK.X(400, 464);
            }
            if (this.aup().jr(1504)) {
                this.aEK.aaU();
            }
        }
        ((jua)this.aEM.rK()).b(this.cmG);
        this.aEM.a(this);
        this.aEM.setObjectType(118);
        this.MessageDelegator.a(this.aEM);
        this.j(1032, this.GUID, this.aEM.getGUID());
        this.cmG.setGUID(this.MessageDelegator.DT());
        this.cmG.a(this);
        this.MessageDelegator.a(this.cmG);
        this.j(1034, this.GUID, this.cmG.getGUID());
        Iterator iterator = this.HM.bWP().values().iterator();
        while (iterator.hasNext()) {
            this.MessageDelegator.a((kof)iterator.next());
        }
        this.iYb.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.iYb);
    }

    private void a(dou dou2) {
        this.vx(dou2.exZ);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caF()) {
            case 13312: {
                switch (sFMessageBase.caC()) {
                    case 13332: {
                        this.a((cqi)sFMessageBase);
                        break;
                    }
                    case 13334: {
                        this.a((dou)sFMessageBase);
                        break;
                    }
                    default: {
                        this.a((yd)sFMessageBase);
                    }
                }
                return;
            }
            case 20480: {
                this.iYb.receiveMessage(sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.caC()) {
            case 11010: {
                this.a((arj)sFMessageBase);
                break;
            }
            case 4354: {
                this.a((dzr)sFMessageBase);
                break;
            }
            case 4357: {
                this.a((idt)sFMessageBase);
                break;
            }
            case 5123: {
                this.iYb.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.MessageDelegator.bv(this.iYb.getGUID());
        if (this.eR() != null) {
            this.MessageDelegator.bv(this.aEM.getGUID());
        }
        if (this.cmG != null) {
            this.MessageDelegator.bv(this.cmG.getGUID());
        }
    }

    private void a(cqi cqi2) {
        if (!this.jkq.LI().isAlive()) {
            return;
        }
        if (cqi2.dTp) {
            this.jkq.pW().BJ(cqi2.UL);
        } else {
            this.jkq.pW().bBG();
        }
    }

    private void a(yd yd2) {
        yd2.l(this.GUID);
        yd2.hD(this.atU().boz());
        this.MessageDelegator.w(yd2);
    }

    private void a(arj arj2) {
        keb keb2 = arj2.aYI;
        if (keb2 == null) {
            dkh.c(5, "SFGroundedMonsterServer", "handleObjectStateUpdateMessage() ObjectState received from client " + arj2.cC() + " is null.");
            return;
        }
        if (arj2.aYJ == null) {
            dkh.c(5, "SFGroundedMonsterServer", "handleObjectStateUpdateMessage() ActiveDirections array received from client " + arj2.cC() + " is null.");
            return;
        }
        this.jkq.b(arj2.aYJ);
        this.jkq.LC().a(keb2, true, false);
    }

    @Override
    public void a(efr efr2) {
        if (this.aEN == null) {
            dkh.c(5, "SFGroundedMonsterServer", "handleFloatAttributeBelowMin() Object " + this.GUID + " does not have a sessionobject.");
            return;
        }
        if (efr2.getType() == 352) {
            if (!this.atE()) {
                return;
            }
            this.b(efr2);
        } else {
            super.a(efr2);
        }
    }

    @Override
    public final void eU() {
        super.eU();
        if (this.jkq.LJ()) {
            assert (!this.aEP);
            this.aEP = true;
        } else {
            this.aEN.CD();
        }
    }

    @Override
    public final void s(boolean bl2) {
        assert (this.aEO == null);
        super.s(bl2);
        float f2 = 3.5f;
        if (f2 == 0.0f) {
            dkh.c(5, "SFGroundedMonsterServer", "handleMonsterObjectDying() DeathAnimationTimerLength is invalid.");
            this.jkq.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
            return;
        }
        this.cb(f2);
        this.aEN.bv(bl2);
    }

    public void yh() {
        assert (this.aEP);
        this.aEN.CD();
        this.aEP = false;
        this.aEQ = false;
    }

    private void b(efr efr2) {
        assert (efr2 != null);
        assert (efr2.getType() == 352);
        kcj kcj2 = this.dDQ.bjm();
        if (kcj2 == null) {
            dkh.c(5, "SFGroundedMonsterServer", "checkLifeModeStatus() LastEventOccured is null. IMPOSSIBLE!");
            this.jkq.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
            return;
        }
        if (kcj2 instanceof fsm) {
            fsm fsm2 = (fsm)kcj2;
            this.dDQ.a(5, fsm2);
            this.jkq.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
        } else {
            this.dDQ.c(5, kcj2.IW, kcj2.NG);
            this.jkq.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
        }
    }

    private void a(dzr dzr2) {
        if (dzr2.dt == null) {
            dkh.c(5, "SFGroundedMonsterServer", "handleTimerCreateResponse() TimerGUID is null. LifeModeTimer could not be created.");
            this.jkq.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
            this.aEO = null;
            return;
        }
        this.aEO = dzr2.dt;
    }

    private void a(idt idt2) {
        SFGUID sFGUID = idt2.dt;
        if (sFGUID == null) {
            dkh.c(5, "SFGroundedMonsterServer", "handleTimerTimeoutMessage() TimerGUID is null.");
            return;
        }
        if (!sFGUID.equals(this.aEO)) {
            dkh.c(5, "SFGroundedMonsterServer", "handleTimerTimeoutMessage() TimerGUID is not equal to LifeModeTimerGUID.");
            dkh.c(5, "SFGroundedMonsterServer", "handleTimerTimeoutMessage() TimerGUID=" + sFGUID + " LifeModeTimerGUID=" + this.aEO);
            return;
        }
        this.aEO = null;
        keb keb2 = this.jkq.LI();
        switch (keb2.bBF()) {
            case 2: {
                this.jkq.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
                break;
            }
            case 3: {
                this.jkq.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
                break;
            }
            default: {
                dkh.c(5, "SFGroundedMonsterServer", "sendTimerCreateMessage() Unhandled lifemode provided: '" + keb2.bXO() + "'");
                return;
            }
        }
    }
}

