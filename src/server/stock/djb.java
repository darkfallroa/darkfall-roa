// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class djb
extends gmv {
    private int ResourceType = -1;
    private int jW = 0;
    private List esE = kvs.Il(5);

    public djb() {
        super(3);
        this.hdM = SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT;
    }

    public djb(int n2) {
        super(n2);
        this.hdM = SFStateObjectConstants$StateObjectTypes.PHYSICAL_OBJECT;
    }

    public final void S(int n2) {
        this.ResourceType = n2;
    }

    public final void aa(int n2) {
        this.jW = n2;
    }

    public final boolean a(dsy dsy2, int n2) {
        if (dsy2 == null) {
            dkh.c(5, "SFPhysicalObjectStateObject", "addAttribute() Attribute is null.");
            return false;
        }
        lme lme2 = (lme)this.wE(dsy2.getType());
        if (lme2 != null) {
            lme2.j(dsy2);
            lme2.bd(2, this.baS());
            this.a(dsy2.getType(), (Integer)n2);
            if (this.aFA.O(this.getGUID(), lme2.aPj())) {
                this.aFA.b(this, lme2.aPj());
            } else {
                dkh.c(5, "SFPhysicalObjectStateObject", "addAttribute() Could not find eventpropertytimer for attribute '" + lme2.cnq().getName() + "'");
                assert (false);
            }
            return true;
        }
        lme2 = new lme();
        lme2.th(dsy2.getType());
        lme2.j(dsy2);
        lme2.bd(1, this.baS());
        this.a(lme2);
        this.a(dsy2.getType(), (Integer)n2);
        return true;
    }

    private boolean b(dsy dsy2, int n2) {
        if (dsy2 == null) {
            dkh.c(5, "SFPhysicalObjectStateObject", "removeAttribute() Attribute is null.");
            return false;
        }
        lme lme2 = (lme)this.wE(dsy2.getType());
        if (lme2 == null) {
            dkh.c(5, "SFPhysicalObjectStateObject", "removeAttribute() Attribute '" + dsy2.getName() + "' was not found.");
            return false;
        }
        lme2.bd(4, this.baS());
        this.a(dsy2.getType(), (Integer)n2);
        this.aFA.c(this, dsy2.getType());
        return true;
    }

    private boolean c(dsy dsy2, int n2) {
        if (dsy2 == null) {
            dkh.c(5, "SFPhysicalObjectStateObject", "updateAttribute() Attribute is null.");
            return false;
        }
        lme lme2 = (lme)this.wE(dsy2.getType());
        if (lme2 == null) {
            dkh.c(5, "SFPhysicalObjectStateObject", "updateAttribute() Attribute '" + dsy2.getName() + "' was not found.");
            return false;
        }
        lme2.j(dsy2);
        lme2.bd(8, this.baS());
        this.a(dsy2.getType(), (Integer)n2);
        return true;
    }

    private boolean a(lof lof2, int n2) {
        assert (lof2 != null);
        lam lam2 = this.c(lof2);
        if (lam2 != null) {
            dkh.c(5, "SFPhysicalObjectStateObject", "addModifierInfo() A property for the modifierinfo already exists.");
            dkh.c(5, "SFPhysicalObjectStateObject", "addModifierInfo() " + lof2);
            return false;
        }
        lam2 = new lam();
        lam2.th(this.bgn());
        lam2.f(lof2);
        lam2.bd(1, this.baS());
        this.a(lam2);
        this.a(lam2.aWz(), (Integer)n2);
        this.esE.add(lam2);
        return true;
    }

    private lam c(lof lof2) {
        int n2 = this.esE.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            lam lam2 = (lam)this.esE.get(i2);
            if (!lam2.cjM().equals(lof2)) continue;
            return lam2;
        }
        return null;
    }

    private boolean b(lof lof2, int n2) {
        assert (lof2 != null);
        lam lam2 = this.c(lof2);
        if (lam2 == null) {
            dkh.c(5, "SFPhysicalObjectStateObject", "removeModifierInfo() The property for the modifierinfo was not found.");
            return false;
        }
        lam2.bd(4, this.baS());
        this.a(lam2.aWz(), (Integer)n2);
        this.aFA.c(this, lam2.aPj());
        return true;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 1: {
                return "ResourceType";
            }
            case 2: {
                return "Quantity";
            }
        }
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
        int n3;
        int n4;
        boolean bl2;
        Object[] objectArray;
        int[] nArray;
        if (cps2.caC() != 12045) {
            dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + cps2.getClass().getName());
            return;
        }
        awd awd2 = (awd)cps2;
        boolean bl3 = false;
        if ((awd2.RV & 1) > 0) {
            if (awd2.jW < 0) {
                dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() Quantity is invalid.");
                return;
            }
            this.jW = awd2.jW;
            this.bg(2, n2);
            bl3 = true;
        }
        if ((awd2.RV & 2) > 0) {
            nArray = awd2.NQ;
            objectArray = awd2.jZ;
            if (nArray == null) {
                dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() EventTypes array is null.");
                return;
            }
            if (objectArray == null) {
                dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() Attributes array is null.");
                return;
            }
            bl2 = false;
            n4 = nArray.length;
            for (n3 = 0; n3 < n4; ++n3) {
                bl2 = false;
                switch (nArray[n3]) {
                    case 1: {
                        bl2 = this.a((dsy)objectArray[n3], n2);
                        break;
                    }
                    case 2: {
                        bl2 = this.c((dsy)objectArray[n3], n2);
                        break;
                    }
                    case 3: {
                        bl2 = this.b((dsy)objectArray[n3], n2);
                        break;
                    }
                    default: {
                        dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() Invalid EventType provided at index " + n3);
                        dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() EventType=" + nArray[n3] + " Attribute='" + ((dsy)objectArray[n3]).getName() + "'");
                    }
                }
                if (!bl2) continue;
                bl3 = true;
            }
        }
        if ((awd2.RV & 4) > 0) {
            nArray = awd2.NQ;
            objectArray = awd2.bmq;
            if (nArray == null) {
                dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() EventTypes array is null.");
                return;
            }
            if (objectArray == null) {
                dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() ModifierInfos array is null.");
                return;
            }
            bl2 = false;
            n4 = nArray.length;
            for (n3 = 0; n3 < n4; ++n3) {
                switch (nArray[n3]) {
                    case 4: {
                        bl2 = this.a((lof)objectArray[n3], n2);
                        break;
                    }
                    case 5: {
                        bl2 = this.b((lof)objectArray[n3], n2);
                        break;
                    }
                    default: {
                        dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() Invalid EventType provided at index " + n3);
                        dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() EventType=" + nArray[n3] + " " + objectArray[n3]);
                    }
                }
                if (!bl2) continue;
                bl3 = true;
            }
        }
        if (bl3) {
            this.baU();
        } else {
            dkh.c(5, "SFPhysicalObjectStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + this.GUID);
        }
    }

    @Override
    public void nb(int n2) {
        fui fui2 = this.wE(n2);
        if (fui2 == null) {
            dkh.c(5, "SFPhysicalObjectStateObject", "notifyEventPropertyTimerTimedOut() Invalid PropertyID provided: " + n2);
            return;
        }
        if (fui2 instanceof lme) {
            lme lme2 = (lme)fui2;
            this.b(lme2);
            this.e(lme2.aWz());
        } else if (fui2 instanceof lam) {
            lam lam2 = (lam)fui2;
            this.b(lam2);
            this.e(lam2.aWz());
            boolean bl2 = this.esE.remove(lam2);
            if (!bl2) {
                dkh.c(5, "SFPhysicalObjectStateObject", "notifyEventPropertyTimerTimedOut() ModifierInfoEventProperty not found.");
                dkh.c(5, "SFPhysicalObjectStateObject", "notifyEventPropertyTimerTimedOut() " + lam2);
            }
        } else {
            this.b(fui2);
            this.e(fui2.aWz());
            dkh.c(5, "SFPhysicalObjectStateObject", "notifyEventPropertyTimerTimedOut() Unknown eventproperty removed: " + fui2.getClass().getName());
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(hsj.bvJ().getName(this.ResourceType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                kyx kyx2 = new kyx();
                kyx2.tj = n2;
                kyx2.Value = this.ResourceType;
                return kyx2;
            }
            case 2: {
                kyx kyx3 = new kyx();
                kyx3.tj = n2;
                kyx3.Value = this.jW;
                return kyx3;
            }
        }
        return super.h(n2, n3);
    }
}

