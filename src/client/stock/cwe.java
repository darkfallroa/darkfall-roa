// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.util.SFGameTime;

public class cwe
extends cxj
implements cdu {
    private cwd rzw;
    private int dvm = 0;
    private double dvn = 0.0;

    public cwe(cwd cwd2) {
        this.rzw = cwd2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.dvm > 0) {
            // empty if block
        }
    }

    @Override
    public void aaf(cej cej2) {
        this.hkn();
    }

    @Override
    public void aag(cej cej2) {
        this.hkn();
    }

    @Override
    public void aab(cej cej2, int n) {
        this.hkn();
    }

    @Override
    public void aaa(cej cej2, int n) {
        this.hkn();
    }

    private void hkn() {
        SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = this.hag().fgb().fmg();
        switch (sFInventoryConstants$InventoryType) {
            default: 
        }
    }

    private void hko() {
        this.rzw.hkm();
    }
}

