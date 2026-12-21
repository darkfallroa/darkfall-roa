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

public abstract class avf
extends aws {
    private SFInventoryConstants$InventoryType grv = null;
    private float grw = 0.0f;
    private Map grx = ner.rzk();
    private avl gry = null;

    public avf() {
        super(3);
        auq auq2 = new auq(true);
        auq2.aly(this.cdb());
        auq2.ail(null);
        auq2.alq(4);
        this.gry = new avl();
        this.gry.aaa(auq2);
    }

    public final void aaa(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        this.grv = sFInventoryConstants$InventoryType;
    }

    public final void abr(float f) {
        this.grw = f;
    }

    public final Map cbf() {
        return this.grx;
    }

    public final avl cbg() {
        return this.gry;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 1: {
                return "InventoryType";
            }
            case 2: {
                return "InventoryMaxWeight";
            }
        }
        return super.ald(n);
    }

    @Override
    public final void aaa(int n, int n2, List list) {
        atj atj2;
        Integer n3;
        if (this.gyt == SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER && (n3 = (Integer)this.had.get(this.gry.cbs().cba())) > n2 && (atj2 = this.gry.cbs().alf(n2)) != null) {
            list.add(atj2);
        }
        this.aaa(this.gry, n2, list);
        Collections.sort(list);
    }

    @Override
    public final void aab(int n, int n2, List list) {
    }

    @Override
    public void aaa(hec hec2, int n) {
        assert (hec2 != null);
        assert (n >= 0);
        switch (hec2.kor()) {
            case 12053: {
                hea hea2 = (hea)hec2;
                if ((hea2.afnn & 1) <= 0) break;
                if (hea2.grw <= 0.0f) {
                    return;
                }
                if (this.grw == hea2.grw) {
                    return;
                }
                this.grw = hea2.grw;
                this.abo(2, n);
                this.ccr();
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 1: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.grv.ordinal();
                return asn2;
            }
            case 2: {
                ask ask2 = new ask();
                ask2.dhv = n;
                ask2.cxp = this.grw;
                return ask2;
            }
        }
        return super.abi(n, n2);
    }

    private void aaa(avl avl2, int n, List list) {
        assert (avl2 != null);
        assert (list != null);
        if (!avl2.cbt()) {
            return;
        }
        int n2 = avl2.cbr().size();
        for (int i = 0; i < n2; ++i) {
            atj atj2;
            avl avl3 = (avl)avl2.cbr().get(i);
            avk avk2 = avl3.cbs();
            Integer n3 = (Integer)this.had.get(avk2.cba());
            if (n3 > n && (atj2 = avk2.alf(n)) != null) {
                if (atj2 instanceof atj) {
                    atj atj3 = atj2;
                    if ((atj3.goz & 1) <= 0 || (atj3.goz & 4) > 0) {
                        // empty if block
                    }
                }
                list.add(atj2);
            }
            if (!avl3.cbt()) continue;
            if (avl3.cbs().cbb()) {
                // empty if block
            }
            this.aaa(avl3, n, list);
        }
    }

    private boolean cbh() {
        if (this.dfl == null) {
            return false;
        }
        if (this.gyt != SFStateObjectConstants$StateObjectTypes.INVENTORY_SERVER) {
            return false;
        }
        if (this.gyu.ehv == 2) {
            return true;
        }
        return this.gyu.ehv == 4;
    }

    protected final void aaa(avl avl2, avl avl3) {
        assert (avl2 != null);
        assert (avl3 != null);
        assert (avl2.cbs() != null);
        assert (avl2.cbs().cbm() != null);
        SFGUID sFGUID = avl2.cbs().cbm();
        if (this.aih(sFGUID)) {
            // empty if block
        }
        avl3.aad(avl2);
        this.grx.put(sFGUID, avl2);
        if (this.cbh()) {
            this.dfl.aaa(sFGUID, this);
        }
    }

    protected final void aaa(avl avl2) {
        assert (avl2 != null);
        assert (avl2.cbs() != null);
        assert (avl2.cbs().cbm() != null);
        SFGUID sFGUID = avl2.cbs().cbm();
        assert (this.aih(sFGUID));
        if (this.cbh()) {
            this.dfl.aaa(sFGUID, this);
        }
    }

    protected final boolean aih(SFGUID sFGUID) {
        assert (sFGUID != null);
        return this.grx.containsKey(sFGUID);
    }

    protected final avl aii(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.gry.cbs().cbm() != null && this.gry.cbs().cbm().equals(sFGUID)) {
            return this.gry;
        }
        return (avl)this.grx.get(sFGUID);
    }

    protected final void aij(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.cbh()) {
            this.dfl.aab(sFGUID, this);
        }
    }

    protected final void aik(SFGUID sFGUID) {
        assert (sFGUID != null);
        avl avl2 = this.aii(sFGUID);
        assert (avl2 != null);
        assert (avl2.cbs() != null);
        assert (avl2.cbs().cbm() != null);
        assert (avl2.cbq() != null);
        avl2.cbq().aaf(avl2);
        this.grx.remove(sFGUID);
    }
}

