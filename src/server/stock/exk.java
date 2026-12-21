// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class exk
extends jku {
    private cat aEK = new cat(this);
    private final faj fGN = new faj(this);
    private fba aEM = new fba();
    private arw aEN = null;
    private SFGUID aEO = null;
    private boolean aEP = false;
    private boolean aEQ = false;

    public exk() {
        super(true);
    }

    @Override
    public final cat yf() {
        return this.aEK;
    }

    @Override
    public final lmp eQ() {
        return this.fGN;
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
        this.aEM.a(this);
        this.aEM.setObjectType(118);
        this.MessageDelegator.a(this.aEM);
        this.j(1032, this.GUID, this.aEM.getGUID());
        Iterator iterator = this.HM.bWP().values().iterator();
        while (iterator.hasNext()) {
            this.MessageDelegator.a((kof)iterator.next());
        }
        this.fGN.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.fGN);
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
                this.fGN.receiveMessage(sFMessageBase);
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.MessageDelegator.bv(this.fGN.getGUID());
        if (this.eR() != null) {
            this.MessageDelegator.bv(this.aEM.getGUID());
        }
    }

    private void a(cqi cqi2) {
        if (!this.jHS.LI().isAlive()) {
            return;
        }
        if (cqi2.dTp) {
            this.jHS.pW().BJ(cqi2.UL);
        } else {
            this.jHS.pW().bBG();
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
            return;
        }
        if (arj2.aYJ == null) {
            return;
        }
        this.jHS.b(arj2.aYJ);
        this.jHS.LC().a(keb2, true, false);
    }

    @Override
    public void a(efr efr2) {
        if (this.aEN == null) {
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
        if (this.jHS.aZS()) {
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
        float f2 = 10.0f;
        if (f2 == 0.0f) {
            this.jHS.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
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
            this.jHS.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
            return;
        }
        if (kcj2 instanceof fsm) {
            fsm fsm2 = (fsm)kcj2;
            this.dDQ.a(5, fsm2);
            this.jHS.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
        } else {
            this.dDQ.c(5, kcj2.IW, kcj2.NG);
            this.jHS.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
        }
    }

    private void a(dzr dzr2) {
        if (dzr2.dt == null) {
            this.jHS.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
            this.aEO = null;
            return;
        }
        this.aEO = dzr2.dt;
    }

    private void a(idt idt2) {
        SFGUID sFGUID = idt2.dt;
        if (sFGUID == null) {
            return;
        }
        if (!sFGUID.equals(this.aEO)) {
            return;
        }
        this.aEO = null;
        keb keb2 = this.jHS.LI();
        switch (keb2.bBF()) {
            case 2: {
                this.jHS.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
                break;
            }
            case 3: {
                this.jHS.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIED);
                break;
            }
            default: {
                return;
            }
        }
    }
}

