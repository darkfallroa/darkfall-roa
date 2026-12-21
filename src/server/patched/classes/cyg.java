// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class cyg {
    protected final exn egI;
    protected exv MessageDelegator = null;
    protected double egJ = 0.0;
    protected double egK = 0.0;
    protected ctc egL = null;
    protected ctc egM = null;

    public cyg(exn exn2) {
        this.egI = exn2;
    }

    public final boolean b(buk buk2) {
        if (this.egI.aKg().KL()) {
            return true;
        }
        if (this.egL != null) {
            return false;
        }
        if (this.egM != null) {
            return false;
        }
        keb keb2 = ((knc)this.egI.aKg()).cdd().LI();
        if (!keb2.isAlive()) {
            return false;
        }
        double d = this.MessageDelegator.yx().TotalTime;
        return d >= this.egJ;
    }

    public final boolean c(buk buk2) {
        if (this.egI.aKg().KL()) {
            return true;
        }
        if (this.egL != null) {
            return false;
        }
        if (this.egM != null) {
            return false;
        }
        keb keb2 = ((knc)this.egI.aKg()).cdd().LI();
        if (!keb2.isAlive()) {
            return false;
        }
        double d = this.MessageDelegator.yx().TotalTime;
        return d >= this.egK;
    }

    public void cleanUp() {
    }

    public final void doTick(SFGameTime sFGameTime) {
        if (this.egJ > 0.0 && sFGameTime.TotalTime > this.egJ) {
            this.alv();
        }
        if (this.egK > 0.0 && sFGameTime.TotalTime > this.egK) {
            this.alx();
        }
    }

    public final void a(ctc ctc2, buk buk2) {
        assert (ctc2 != null);
        assert (buk2 != null);
        if (this.egL != null) {
            dkh.c((int)5, (String)"SFInventoryConstraintManager", (String)"handleDelayedAttachMessage() DelayedMessage is already set.");
            return;
        }
        this.egL = ctc2;
        this.egJ = this.MessageDelegator.yx().TotalTime + this.d(buk2);
        this.alu();
    }

    public final void b(ctc ctc2, buk buk2) {
        assert (ctc2 != null);
        assert (buk2 != null);
        if (this.egM != null) {
            dkh.c((int)5, (String)"SFInventoryConstraintManager", (String)"handleDelayedDetachMessage() DelayedMessage is already set.");
            return;
        }
        this.egM = ctc2;
        this.egK = this.MessageDelegator.yx().TotalTime + this.e(buk2);
        this.alw();
    }

    public void initialize() {
        this.MessageDelegator = this.egI.getMessageDelegator();
    }

    public final void eX(SFGUID sFGUID) {
        if (this.egL != null && this.egL.dZg.equalsWithoutNodeID(sFGUID)) {
            this.aly();
            return;
        }
        if (this.egM != null && this.egM.dZg.equalsWithoutNodeID(sFGUID)) {
            this.aly();
            return;
        }
    }

    public final void h(keb keb2) {
        if (this.egL == null && this.egM == null) {
            return;
        }
    }

    public final void c(loa loa2) {
        if (this.egL == null && this.egM == null) {
            return;
        }
        if (arc.fe(loa2.gQ())) {
            return;
        }
        this.aly();
    }

    protected abstract void alu();

    protected void alv() {
        this.egL = null;
        this.egJ = 0.0;
    }

    protected abstract void alw();

    protected void alx() {
        this.egM = null;
        this.egK = 0.0;
    }

    protected void aly() {
        this.egL = null;
        this.egJ = 0.0;
        this.egM = null;
        this.egK = 0.0;
    }

    private double d(buk buk2) {
        if (DfRoa64EquipmentTiming.instantHands(buk2)) {
            return 0.0;
        }
        if (DfRoa64EquipmentTiming.fastAttach(this, buk2)) {
            return DfRoa64EquipmentTiming.scale(0.75);
        }
        boolean bl = this.f(buk2);
        double d = 1.0;
        if (!bl) {
            d = 1.0;
        }
        if (hsj.bvJ().isDescendant(buk2.br(), lft.kZU)) {
            if (buk2.zr() != null) {
                switch (clm.dJl[buk2.zr().ordinal()]) {
                    case 1: {
                        return DfRoa64EquipmentTiming.scale(7.5 * d);
                    }
                    case 2: {
                        return DfRoa64EquipmentTiming.scale(10.0 * d);
                    }
                }
                return DfRoa64EquipmentTiming.scale(3.5 * d);
            }
            return DfRoa64EquipmentTiming.scale(3.5 * d);
        }
        if (hsj.bvJ().isDescendant(buk2.br(), lft.kZV)) {
            return DfRoa64EquipmentTiming.scale(20.0 * d);
        }
        if (hsj.bvJ().isDescendant(buk2.br(), lft.lah)) {
            if (buk2.zr() != null) {
                switch (clm.dJl[buk2.zr().ordinal()]) {
                    case 1: {
                        return DfRoa64EquipmentTiming.scale(7.5 * d);
                    }
                    case 2: {
                        return DfRoa64EquipmentTiming.scale(10.0 * d);
                    }
                }
                return DfRoa64EquipmentTiming.scale(3.0 * d);
            }
            return DfRoa64EquipmentTiming.scale(3.0 * d);
        }
        return DfRoa64EquipmentTiming.scale(5.0 * d);
    }

    private double e(buk buk2) {
        if (DfRoa64EquipmentTiming.instantHands(buk2)) {
            return 0.0;
        }
        if (hsj.bvJ().isDescendant(buk2.br(), lft.kZU)) {
            if (buk2.zr() != null) {
                switch (clm.dJl[buk2.zr().ordinal()]) {
                    case 1: {
                        return DfRoa64EquipmentTiming.scale(7.5);
                    }
                    case 2: {
                        return DfRoa64EquipmentTiming.scale(10.0);
                    }
                }
                return DfRoa64EquipmentTiming.scale(3.5);
            }
            return DfRoa64EquipmentTiming.scale(3.5);
        }
        if (hsj.bvJ().isDescendant(buk2.br(), lft.kZV)) {
            return DfRoa64EquipmentTiming.scale(20.0);
        }
        if (hsj.bvJ().isDescendant(buk2.br(), lft.lah)) {
            return DfRoa64EquipmentTiming.scale(3.0);
        }
        return DfRoa64EquipmentTiming.scale(2.5);
    }

    private boolean f(buk buk2) {
        if (this.egI.isServerObject()) {
            buk buk3 = ((jua)this.egI.rK()).c(buk2.zr());
            return buk3 != null;
        }
        buk buk4 = ((hxm)this.egI.rK()).c(buk2.zr());
        return buk4 != null;
    }
}

