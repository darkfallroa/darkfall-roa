// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public abstract class fui {
    private static final Integer gUo = new Integer(0);
    private SFStateObjectConstants$EventPropertyTypes NM = null;
    private Integer gUp = gUo;
    protected boolean gUq = false;
    protected hyr[] gUr = null;

    public fui(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes) {
        this.NM = sFStateObjectConstants$EventPropertyTypes;
    }

    public final SFStateObjectConstants$EventPropertyTypes aWy() {
        return this.NM;
    }

    public final int aPj() {
        return this.gUp;
    }

    public final void th(int n2) {
        this.gUp = new Integer(n2);
    }

    public final Integer aWz() {
        return this.gUp;
    }

    public final boolean aWA() {
        return this.gUq;
    }

    public final void BL() {
        assert (this.gUr != null);
        StringBuilder stringBuilder = new StringBuilder("Content of: ");
        stringBuilder.append(this.getClass().getSimpleName());
        int n2 = this.gUr.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append("EventTime[");
            stringBuilder.append(i2);
            stringBuilder.append("]: ");
            stringBuilder.append(this.gUr[i2]);
        }
    }

    public final String getEventPropertyName() {
        return this.NM.name();
    }

    public abstract all cl(int var1);

    public final int ur(int n2) {
        hyr hyr2 = this.ut(n2);
        if (hyr2 == null) {
            return 0;
        }
        return hyr2.wb;
    }

    public final void bd(int n2, int n3) {
        assert (n2 > 0);
        assert (n3 >= 0);
        hyr hyr2 = this.ut(n2);
        if (hyr2 == null) {
            return;
        }
        hyr2.wb = n3;
        if (n2 == 2) {
            this.gUq = false;
        } else if (n2 == 4) {
            this.gUq = true;
        }
        if (hyr2 instanceof jlt) {
            jlt jlt2 = (jlt)hyr2;
            hyr2 = this.ut(jlt2.jKg);
            if (hyr2 == null) {
                return;
            }
            hyr2.reset();
        }
    }

    public final void us(int n2) {
        hyr hyr2 = this.ut(n2);
        if (hyr2 == null) {
            return;
        }
        hyr2.reset();
    }

    protected final String dQ(int n2) {
        switch (n2) {
            case 1: {
                return "AddedPropertyEvent";
            }
            case 4: {
                return "RemovedPropertyEvent";
            }
            case 8: {
                return "UpdatedPropertyEvent";
            }
            case 2: {
                return "AddedPropertyAgainEvent";
            }
            case 16: {
                return "CostChangedEvent";
            }
            case 32: {
                return "DurabilityChangedEvent";
            }
            case 64: {
                return "ParentChangedEvent";
            }
            case 128: {
                return "QuantityChangedEvent";
            }
            case 256: {
                return "WeightChangedEvent";
            }
            case 512: {
                return "AttachedObjectEvent";
            }
            case 1024: {
                return "DetachedObjectEvent";
            }
            case 2048: {
                return "SheathedObjectEvent";
            }
            case 4096: {
                return "UnsheathedObjectEvent";
            }
            case 8192: {
                return "DepositedObjectEvent";
            }
            case 16384: {
                return "WithdrewObjectEvent";
            }
            case 32768: {
                return "ChangedSlotEvent";
            }
        }
        return "Undefined eventtype provided: " + n2;
    }

    protected final hyr ut(int n2) {
        assert (this.gUr != null);
        int n3 = this.gUr.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.gUr[i2].aGI != n2) continue;
            return this.gUr[i2];
        }
        return null;
    }

    protected final boolean uu(int n2) {
        return n2 == -1;
    }
}

