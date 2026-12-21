// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public abstract class cdl
extends cgf {
    protected cds oid;
    protected cdd oof = null;
    protected boolean oog = true;
    protected boolean ooh = true;
    protected boolean ooi = true;
    protected double ooj = 0.0;
    protected double ook = 0.0;
    protected double ool = 0.0;
    protected double oom = 0.0;
    protected double oon = 0.0;
    private List ooo = ner.rzj();

    public final cds foq() {
        return this.oid;
    }

    public final cdd fos() {
        return this.oof;
    }

    public final void aab(cds cds2) {
        this.oid = cds2;
        this.oog = this.oid instanceof css;
        if (this.fgb() != null) {
            this.fgb().aaa(this.oid);
        }
        if (this.oid != null && this.oid instanceof cuv) {
            this.oof = new cdf(this);
            this.oof.initialize();
        }
    }

    public final void alb(boolean bl) {
        this.ooh = bl;
    }

    public final void alc(boolean bl) {
        this.ooi = bl;
    }

    public abstract cdb fgb();

    public abstract void aab(cdb var1);

    @Override
    public final void addRelation(dyr dyr2) {
        if (dyr2 == null) {
            nhv.aav(5, "SFInventoryManager", "addRelation() NewRelation is null.");
            return;
        }
        if (dyr2.ccb().equals(this.GUID) && dyr2.ccc().equals(this.GUID)) {
            nhv.aav(5, "SFInventoryManager", "addRelation() Both relation startpoint and endpoint equals GUID: " + String.valueOf(this.GUID));
            return;
        }
        switch (dyr2.getRelationType()) {
            case 1031: {
                cdb cdb2 = (cdb)this.MessageDelegator.aad(dyr2.ccc());
                if (cdb2 == null) {
                    nhv.aav(5, "SFInventoryManager", "addRelation() Inventory " + String.valueOf(dyr2.ccc()) + " was not found.");
                    return;
                }
                if (this.fgb() == null) {
                    this.aab(cdb2);
                    this.fgb().aaa(this.oid);
                    break;
                }
                if (this.fgb().getGUID().equals(cdb2.getGUID())) {
                    nhv.aav(5, "SFInventoryManager", "addRelation() Object already contains inventory " + String.valueOf(cdb2.getGUID()));
                    break;
                }
                this.aab(cdb2);
                this.fgb().aaa(this.oid);
                break;
            }
            default: {
                super.addRelation(dyr2);
            }
        }
    }

    @Override
    public void cleanUp() {
        if (this.oof != null) {
            this.oof.cleanUp();
        }
    }

    public abstract cdi ase(SFGUID var1);

    @Override
    public void initialize() {
        super.initialize();
        if (this.oid != null && this.oid instanceof cux) {
            this.oof = new cdg(this);
            this.oof.initialize();
        }
    }

    public abstract boolean ano();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kov()) {
            case 7936: {
                this.aaa((fwj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void removeRelation(dyr dyr2) {
        if (dyr2 == null) {
            nhv.aav(5, "SFInventoryManager", "removeRelation() Relation is null.");
            return;
        }
        if (dyr2.ccb().equals(this.GUID) && dyr2.ccc().equals(this.GUID)) {
            nhv.aav(5, "SFInventoryManager", "removeRelation() Both relation startpoint and endpoint equals GUID: " + String.valueOf(this.GUID));
            return;
        }
        switch (dyr2.getRelationType()) {
            case 1031: {
                if (this.fgb() == null) {
                    nhv.aav(5, "SFInventoryManager", "removeRelation() Inventory is null for object " + String.valueOf(this.GUID));
                    return;
                }
                if (!this.fgb().getGUID().equals(dyr2.ccc())) {
                    nhv.aav(5, "SFInventoryManager", "removeRelation() " + String.valueOf(this.GUID) + " is not connected to inventory " + String.valueOf(dyr2.ccc()) + " but to " + String.valueOf(this.fgb().getGUID()));
                    return;
                }
                this.fgb().aaa((cds)null);
                this.aab((cdb)null);
                break;
            }
            default: {
                super.removeRelation(dyr2);
            }
        }
    }

    protected final boolean asv(SFGUID sFGUID) {
        assert (sFGUID != null);
        cdi cdi2 = this.ase(sFGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryManager", "canMoveItemFromBackpack() Could not find item " + String.valueOf(sFGUID));
            return false;
        }
        return !SFResourceConstants.bup(cdi2.getResourceType());
    }

    protected void aaa(fwj fwj2) {
        switch (fwj2.kor()) {
            default: 
        }
        this.fgb().receiveMessage(fwj2);
    }

    protected final boolean fot() {
        double d = this.MessageDelegator.fcs().TotalTime;
        return d < this.ooj + 0.5;
    }

    protected final boolean fou() {
        double d = this.MessageDelegator.fcs().TotalTime;
        return d < this.oon + 1.0;
    }

    protected final boolean fov() {
        int n = 25;
        if (SFDarkfallConfig.dep.isGM()) {
            n = 100;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        if (this.ooo.size() >= n) {
            if (d < (Double)this.ooo.get(0) + 600.0) {
                return true;
            }
            this.ooo.remove(0);
        }
        this.ooo.add(d);
        return false;
    }

    protected final double fow() {
        double d = this.MessageDelegator.fcs().TotalTime;
        return (Double)this.ooo.get(0) + 600.0 - d;
    }

    protected final boolean fox() {
        if (this.oid.dpd()) {
            return false;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        return d < this.ook + 0.1;
    }

    protected final boolean foy() {
        if (this.oid.dpd()) {
            return false;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        return d < this.ool + 0.5;
    }

    protected final boolean aas(cdi cdi2) {
        if (this.oid.dpd()) {
            return false;
        }
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(cdi2.getResourceType());
        if (njb2.sjl() || njb2.mjh() || njb2.sjm() || njb2.sjn() || rnv.fet(cdi2.getResourceType())) {
            return false;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        return d < this.ool + 0.5;
    }

    public final double foz() {
        return this.oom;
    }

    public final boolean fpa() {
        if (this.oom <= 0.0) {
            return false;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        return d < this.oom + 0.75;
    }

    protected final boolean aaa(cdi cdi2, ceh ceh2) {
        if (cdi2 == null || ceh2 == null) {
            return false;
        }
        if (!(ceh2 instanceof cew)) {
            return false;
        }
        return this.aat(cdi2);
    }

    protected final boolean aat(cdi cdi2) {
        if (cdi2 == null) {
            return false;
        }
        return SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.ulo);
    }

    protected final boolean abr(SFGUID sFGUID, SFGUID sFGUID2) {
        cew cew2 = this.fgb().fmi().frg();
        if (cew2 != null) {
            if (sFGUID != null && sFGUID.equals(cew2.getGUID())) {
                return true;
            }
            if (sFGUID2 != null && sFGUID2.equals(cew2.getGUID())) {
                return true;
            }
        }
        return false;
    }
}

