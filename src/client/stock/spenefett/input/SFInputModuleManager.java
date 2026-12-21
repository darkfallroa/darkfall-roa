// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input;

import java.util.List;
import spenefett.module.SFModuleBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class SFInputModuleManager
extends SFModuleBase {
    private lkv bdav = new lkv();

    @Override
    public void aaa(mcz mcz2, int n) {
        if (mcz2.qtc() == 22 && mcz2.qtf().equals(max.bizj)) {
            this.bdav.aab(mcz2);
        } else if (mcz2.qtc() == 22 && !mcz2.qtf().equals(max.bizj)) {
            this.bdav.aaa(mcz2);
        } else if (mcz2.qtc() == 2) {
            this.biyg.add(mcz2);
        } else if (mcz2.qtc() == 126 && !mcz2.qtf().equals(max.bizj)) {
            this.bdav.aab(mcz2);
        } else if (mcz2.qtc() == 221 && !mcz2.qtf().equals(max.bizj)) {
            this.bdav.aaa(mcz2);
        } else {
            this.biya.put(mcz2.qte(), mcz2);
        }
    }

    @Override
    public void abj() {
        this.biyf = new maw();
        this.biyf.aji(0, 1);
        this.biyf.setName(this.getClass().getName());
        this.biyf.dmj(5);
        this.biyf.cga(0);
        this.biyf.ajj(1, 14);
        this.biyf.ajj(1, 22);
        this.biyf.ajj(1, 126);
        this.biyf.ajj(1, 221);
    }

    @Override
    public void aaa(List list, int n) {
        if (n == 1) {
            this.aaa(list);
        }
    }

    protected void aaa(List list) {
        this.biyg.addAll(list);
        this.biyf.cga(1);
        this.biye = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    @Override
    public void cleanUp() {
        if (this.bdav.qfs()) {
            this.bdav.qfr();
        }
    }

    @Override
    public void aae(SFGameTime sFGameTime) {
        if (!this.bdav.qfs()) {
            this.bdav.qfq();
        }
        this.bdav.aad(sFGameTime.TotalTime, sFGameTime.FrameTime, sFGameTime.TickCount);
    }
}

