// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public abstract class kqe
extends esw
implements czu {
    protected int dTj = 0;
    protected float dTk = 1.0f;
    protected float kGy = 1.0f;
    protected hzz kGz = null;
    protected List kGA = kvs.Il(8);
    private SFGUID aau = null;
    protected String ph = null;

    public kqe() {
        this.ObjectType = 65;
    }

    public final int ced() {
        return this.dTj;
    }

    public final void qA(int n2) {
        this.dTj = n2;
    }

    public final float cee() {
        return this.dTk;
    }

    public final void fE(float f2) {
        this.dTk = f2;
    }

    public final float cef() {
        return this.kGy;
    }

    public final void jy(float f2) {
        this.kGy = f2;
    }

    public kna rK() {
        return this.kGz;
    }

    public hzz ceg() {
        return this.kGz;
    }

    public final SFGUID DI() {
        return this.aau;
    }

    public final void gJ(SFGUID sFGUID) {
        this.aau = sFGUID;
    }

    public final String getVendorName() {
        return this.ph;
    }

    public final void fM(String string) {
        this.ph = string;
    }

    @Override
    public final void addRelation(abg abg2) {
        switch (abg2.getRelationType()) {
            case 1029: {
                kof kof2 = this.MessageDelegator.br(abg2.rH());
                if (kof2 == null) {
                    dkh.c(5, "SFInteractionManager", "addRelation() EndPoint " + abg2.rH() + " of relation is null.");
                    return;
                }
                if (!(kof2 instanceof ffc)) {
                    dkh.c(5, "SFInteractionManager", "addRelation() EndPoint " + abg2.rH() + " is not an interactionlogic: " + kof2.getClass().getName());
                    return;
                }
                ffc ffc2 = (ffc)kof2;
                this.c(ffc2);
                break;
            }
            case 1030: {
                kof kof3 = this.MessageDelegator.br(abg2.rH());
                if (kof3 instanceof hzz) {
                    this.kGz = (hzz)kof3;
                    this.kGz.a(this);
                    this.bHu();
                    break;
                }
                dkh.c(5, "SFInteractionManager", "addRelation() EndPoint " + abg2.rH() + " is not an inventory: " + kof3.getClass().getName());
                break;
            }
            default: {
                super.addRelation(abg2);
            }
        }
    }

    public final boolean ceh() {
        return this.HK(1);
    }

    @Override
    public final void removeRelation(abg abg2) {
        switch (abg2.getRelationType()) {
            case 1029: {
                ffc ffc2 = this.mf(abg2.rH());
                if (ffc2 == null) {
                    dkh.c(5, "SFInteractionManager", "removeRelation() InteractionLogic " + abg2.rH() + " was not found.");
                    return;
                }
                this.d(ffc2);
                break;
            }
            case 1030: {
                if (this.kGz == null) break;
                if (!this.kGz.getGUID().equals(abg2.rH())) {
                    dkh.c(5, "SFInteractionManager", "removeRelation() Inventory " + this.kGz.getGUID() + " does not equal EndPoint " + abg2.rH());
                    return;
                }
                this.kGz.a((czu)null);
                this.kGz = null;
                this.bHv();
                break;
            }
            default: {
                super.removeRelation(abg2);
            }
        }
    }

    protected void bHu() {
    }

    protected void bHv() {
    }

    public final void c(ffc ffc2) {
        if (this.HK(ffc2.aOe())) {
            dkh.c(5, "SFInteractionManager", "addInteractionLogic() InteractionManager " + this.GUID + " already contains interactionlogic of type " + ffc2.aOe());
            return;
        }
        this.kGA.add(ffc2);
        if (!this.Initialized) {
            return;
        }
        ffc2.a(this);
        if ((this.dTj & ffc2.aOe()) <= 0) {
            this.dTj |= ffc2.aOe();
        }
        this.b(ffc2);
    }

    public final ffc HJ(int n2) {
        int n3 = this.kGA.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            ffc ffc2 = (ffc)this.kGA.get(i2);
            if (ffc2.aOe() != n2) continue;
            return ffc2;
        }
        dkh.c(5, "SFInteractionManager", "getInteractionLogic() InteractionLogic with type=" + n2 + " was not found.");
        return null;
    }

    public final ffc mf(SFGUID sFGUID) {
        int n2 = this.kGA.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ffc ffc2 = (ffc)this.kGA.get(i2);
            if (!ffc2.getGUID().equals(sFGUID)) continue;
            return ffc2;
        }
        dkh.c(5, "SFInteractionManager", "getInteractionLogic() InteractionLogic with GUID=" + sFGUID + " was not found.");
        return null;
    }

    public final void d(ffc ffc2) {
        assert (this.Initialized);
        if (!this.HK(ffc2.aOe())) {
            dkh.c(5, "SFInteractionManager", "removeInteractionLogic() InteractionManager " + this.GUID + " doesn't contain interactionlogic of type " + ffc2.aOe());
            return;
        }
        this.kGA.remove(ffc2);
        if (!this.Initialized) {
            return;
        }
        ffc2.a((kqe)null);
    }

    protected final boolean HK(int n2) {
        int n3 = this.kGA.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            ffc ffc2 = (ffc)this.kGA.get(i2);
            if (ffc2.aOe() != n2) continue;
            return true;
        }
        return false;
    }

    protected void b(ffc ffc2) {
    }

    protected final void cei() {
        int n2 = this.kGA.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ((ffc)this.kGA.get(i2)).aOh();
        }
    }

    @Override
    public int br() {
        return -1;
    }

    public final SFGUID cp() {
        return null;
    }

    @Override
    public final boolean KL() {
        return false;
    }
}

