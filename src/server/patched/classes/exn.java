// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class exn
extends esw {
    protected czu fGQ;
    protected cyg fGR = null;
    protected boolean fGS = true;
    protected boolean bro = true;
    protected double fGT = 0.0;
    protected double fGU = 0.0;
    protected double fGV = 0.0;

    public final czu aKg() {
        return this.fGQ;
    }

    public final cyg aKh() {
        return this.fGR;
    }

    public final void a(czu czu2) {
        this.fGQ = czu2;
        this.fGS = this.fGQ instanceof drx;
        if (this.rK() != null) {
            this.rK().a(this.fGQ);
        }
        if (this.fGQ != null && this.fGQ instanceof dll) {
            this.fGR = new cxk(this);
            this.fGR.initialize();
        }
    }

    public final void hM(boolean bl) {
        this.bro = bl;
    }

    public abstract kna rK();

    public abstract void a(kna var1);

    public final void addRelation(abg abg2) {
        if (abg2 == null) {
            dkh.c((int)5, (String)"SFInventoryManager", (String)"addRelation() NewRelation is null.");
            return;
        }
        if (abg2.rG().equals((Object)this.GUID) && abg2.rH().equals((Object)this.GUID)) {
            dkh.c((int)5, (String)"SFInventoryManager", (String)("addRelation() Both relation startpoint and endpoint equals GUID: " + this.GUID));
            return;
        }
        switch (abg2.getRelationType()) {
            case 1031: {
                kna kna2 = (kna)this.MessageDelegator.br(abg2.rH());
                if (kna2 == null) {
                    dkh.c((int)5, (String)"SFInventoryManager", (String)("addRelation() Inventory " + abg2.rH() + " was not found."));
                    return;
                }
                if (this.rK() == null) {
                    this.a(kna2);
                    this.rK().a(this.fGQ);
                    break;
                }
                if (this.rK().getGUID().equals((Object)kna2.getGUID())) {
                    dkh.c((int)5, (String)"SFInventoryManager", (String)("addRelation() Object already contains inventory " + kna2.getGUID()));
                    break;
                }
                this.a(kna2);
                this.rK().a(this.fGQ);
                break;
            }
            default: {
                super.addRelation(abg2);
            }
        }
    }

    public void cleanUp() {
        if (this.fGR != null) {
            this.fGR.cleanUp();
        }
    }

    public abstract buk e(SFGUID var1);

    public void initialize() {
        super.initialize();
        if (this.fGQ != null && this.fGQ instanceof beo) {
            this.fGR = new dln(this);
            this.fGR.initialize();
        }
    }

    public abstract boolean isServerObject();

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caF()) {
            case 7936: {
                this.a((jnu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final void removeRelation(abg abg2) {
        if (abg2 == null) {
            dkh.c((int)5, (String)"SFInventoryManager", (String)"removeRelation() Relation is null.");
            return;
        }
        if (abg2.rG().equals((Object)this.GUID) && abg2.rH().equals((Object)this.GUID)) {
            dkh.c((int)5, (String)"SFInventoryManager", (String)("removeRelation() Both relation startpoint and endpoint equals GUID: " + this.GUID));
            return;
        }
        switch (abg2.getRelationType()) {
            case 1031: {
                if (this.rK() == null) {
                    dkh.c((int)5, (String)"SFInventoryManager", (String)("removeRelation() Inventory is null for object " + this.GUID));
                    return;
                }
                if (!this.rK().getGUID().equals((Object)abg2.rH())) {
                    dkh.c((int)5, (String)"SFInventoryManager", (String)("removeRelation() " + this.GUID + " is not connected to inventory " + abg2.rH() + " but to " + this.rK().getGUID()));
                    return;
                }
                this.rK().a((czu)null);
                this.a((kna)null);
                break;
            }
            default: {
                super.removeRelation(abg2);
            }
        }
    }

    protected final boolean gz(SFGUID sFGUID) {
        assert (sFGUID != null);
        buk buk2 = this.e(sFGUID);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryManager", (String)("canMoveItemFromBackpack() Could not find item " + sFGUID));
            return false;
        }
        return !lft.Km(buk2.br());
    }

    protected void a(jnu jnu2) {
        switch (jnu2.caC()) {
            default: 
        }
        this.rK().receiveMessage((SFMessageBase)jnu2);
    }

    protected final boolean aKi() {
        double d = this.MessageDelegator.yx().TotalTime;
        return d < this.fGT + 0.5;
    }

    protected final boolean aKj() {
        if (this.fGQ.KL()) {
            return false;
        }
        double d = this.MessageDelegator.yx().TotalTime;
        return d < this.fGU + 0.1;
    }

    protected final boolean aKk() {
        if (DfRoa64EquipmentTiming.unlocked()) {
            return false;
        }
        if (this.fGQ.KL()) {
            return false;
        }
        double d = this.MessageDelegator.yx().TotalTime;
        return d < this.fGV + DfCombatTuning.PAPERDOLL_LOCK_S;
    }

    protected final boolean D(SFGUID sFGUID, SFGUID sFGUID2) {
        ewq ewq2 = this.rK().ccW().apg();
        if (ewq2 != null) {
            if (sFGUID.equals((Object)ewq2.getGUID())) {
                return true;
            }
            if (sFGUID2.equals((Object)ewq2.getGUID())) {
                return true;
            }
        }
        return false;
    }
}

