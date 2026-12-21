// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public abstract class auw {
    private static final Integer grg = new Integer(0);
    private SFStateObjectConstants$EventPropertyTypes dhr = null;
    private Integer grh = grg;
    protected boolean gri = false;
    protected auy[] grj = null;

    public auw(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes) {
        this.dhr = sFStateObjectConstants$EventPropertyTypes;
    }

    public final SFStateObjectConstants$EventPropertyTypes cay() {
        return this.dhr;
    }

    public final int caz() {
        return this.grh;
    }

    public final void aly(int n) {
        this.grh = new Integer(n);
    }

    public final Integer cba() {
        return this.grh;
    }

    public final boolean cbb() {
        return this.gri;
    }

    public final void cbc() {
        assert (this.grj != null);
        StringBuilder stringBuilder = new StringBuilder("Content of: ");
        stringBuilder.append(this.getClass().getSimpleName());
        int n = this.grj.length;
        for (int i = 0; i < n; ++i) {
            stringBuilder.append("EventTime[");
            stringBuilder.append(i);
            stringBuilder.append("]: ");
            stringBuilder.append(this.grj[i]);
        }
    }

    public final String cbd() {
        return this.dhr.name();
    }

    public abstract atj alf(int var1);

    public final int alz(int n) {
        auy auy2 = this.amc(n);
        if (auy2 == null) {
            return 0;
        }
        return auy2.gli;
    }

    public final void abn(int n, int n2) {
        assert (n > 0);
        assert (n2 >= 0);
        auy auy2 = this.amc(n);
        if (auy2 == null) {
            return;
        }
        auy2.gli = n2;
        if (n == 2) {
            this.gri = false;
        } else if (n == 4) {
            this.gri = true;
        }
        if (auy2 instanceof auz) {
            auz auz2 = (auz)auy2;
            auy2 = this.amc(auz2.gro);
            if (auy2 == null) {
                return;
            }
            auy2.reset();
        }
    }

    public final void ama(int n) {
        auy auy2 = this.amc(n);
        if (auy2 == null) {
            return;
        }
        auy2.reset();
    }

    protected final String amb(int n) {
        switch (n) {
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
        return "Undefined eventtype provided: " + n;
    }

    protected final auy amc(int n) {
        assert (this.grj != null);
        int n2 = this.grj.length;
        for (int i = 0; i < n2; ++i) {
            if (this.grj[i].grm != n) continue;
            return this.grj[i];
        }
        return null;
    }

    protected final boolean amd(int n) {
        return n == -1;
    }
}

