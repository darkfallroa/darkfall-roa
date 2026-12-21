// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.util.SFGUID;

public abstract class irq
extends gmv {
    private SFInventoryConstants$InventoryType gWe = null;
    private float jaW = 0.0f;
    private Map epC = kvs.cgz();
    private gib jeQ = null;

    public irq() {
        super(3);
        hkn hkn2 = new hkn(true);
        hkn2.th(this.bgn());
        hkn2.setGUID(null);
        hkn2.zH(4);
        this.jeQ = new gib();
        this.jeQ.a(hkn2);
    }

    public final void d(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        this.gWe = sFInventoryConstants$InventoryType;
    }

    public final void in(float f2) {
        this.jaW = f2;
    }

    public final Map aoX() {
        return this.epC;
    }

    public final gib bIF() {
        return this.jeQ;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 1: {
                return "InventoryType";
            }
            case 2: {
                return "InventoryMaxWeight";
            }
        }
        return super.av(n2);
    }

    @Override
    public final void a(int n2, int n3, List list) {
        all all2;
        Integer n4;
        if (this.hdM == SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER && (n4 = (Integer)this.huc.get(this.jeQ.beM().aWz())) > n3 && (all2 = this.jeQ.beM().cl(n3)) != null) {
            list.add(all2);
        }
        this.a(this.jeQ, n3, list);
        Collections.sort(list);
    }

    @Override
    public final void b(int n2, int n3, List list) {
    }

    @Override
    public void a(cps cps2, int n2) {
        assert (cps2 != null);
        assert (n2 >= 0);
        switch (cps2.caC()) {
            case 12053: {
                khz khz2 = (khz)cps2;
                if ((khz2.RV & 1) <= 0) break;
                if (khz2.jaW <= 0.0f) {
                    return;
                }
                if (this.jaW == khz2.jaW) {
                    return;
                }
                this.jaW = khz2.jaW;
                this.bg(2, n2);
                this.baU();
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                kyx kyx2 = new kyx();
                kyx2.tj = n2;
                kyx2.Value = this.gWe.ordinal();
                return kyx2;
            }
            case 2: {
                fmq fmq2 = new fmq();
                fmq2.tj = n2;
                fmq2.ake = this.jaW;
                return fmq2;
            }
        }
        return super.h(n2, n3);
    }

    private void a(gib gib2, int n2, List list) {
        assert (gib2 != null);
        assert (list != null);
        if (!gib2.xB()) {
            return;
        }
        int n3 = gib2.xz().size();
        for (int i2 = 0; i2 < n3; ++i2) {
            all all2;
            gib gib3 = (gib)gib2.xz().get(i2);
            cii cii2 = gib3.beM();
            Integer n4 = (Integer)this.huc.get(cii2.aWz());
            if (n4 > n2 && (all2 = cii2.cl(n2)) != null) {
                if (all2 instanceof all) {
                    all all3 = all2;
                    if ((all3.aGI & 1) <= 0 || (all3.aGI & 4) > 0) {
                        // empty if block
                    }
                }
                list.add(all2);
            }
            if (!gib3.xB()) continue;
            if (gib3.beM().aWA()) {
                // empty if block
            }
            this.a(gib3, n2, list);
        }
    }

    private boolean bIG() {
        if (this.aFA == null) {
            return false;
        }
        if (this.hdM != SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER) {
            return false;
        }
        if (this.hdN.gYN == 2) {
            return true;
        }
        return this.hdN.gYN == 4;
    }

    protected final void a(gib gib2, gib gib3) {
        assert (gib2 != null);
        assert (gib3 != null);
        assert (gib2.beM() != null);
        assert (gib2.beM().getGUID() != null);
        SFGUID sFGUID = gib2.beM().getGUID();
        if (this.fn(sFGUID)) {
            // empty if block
        }
        gib3.c(gib2);
        this.epC.put(sFGUID, gib2);
        if (this.bIG()) {
            this.aFA.a(sFGUID, this);
        }
    }

    protected final void f(gib gib2) {
        assert (gib2 != null);
        assert (gib2.beM() != null);
        assert (gib2.beM().getGUID() != null);
        SFGUID sFGUID = gib2.beM().getGUID();
        assert (this.fn(sFGUID));
        if (this.bIG()) {
            this.aFA.a(sFGUID, this);
        }
    }

    protected final boolean fn(SFGUID sFGUID) {
        assert (sFGUID != null);
        return this.epC.containsKey(sFGUID);
    }

    protected final gib ki(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.jeQ.beM().getGUID() != null && this.jeQ.beM().getGUID().equals(sFGUID)) {
            return this.jeQ;
        }
        return (gib)this.epC.get(sFGUID);
    }

    protected final void kj(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.bIG()) {
            this.aFA.b(sFGUID, this);
        }
    }

    protected final void kk(SFGUID sFGUID) {
        assert (sFGUID != null);
        gib gib2 = this.ki(sFGUID);
        assert (gib2 != null);
        assert (gib2.beM() != null);
        assert (gib2.beM().getGUID() != null);
        assert (gib2.beL() != null);
        gib2.beL().e(gib2);
        this.epC.remove(sFGUID);
    }
}

