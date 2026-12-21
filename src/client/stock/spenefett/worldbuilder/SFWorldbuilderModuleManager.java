// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder;

import java.util.List;
import spenefett.module.SFModuleBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class SFWorldbuilderModuleManager
extends SFModuleBase {
    protected men bvza = null;
    nvk bvzb = null;

    @Override
    public void abj() {
        this.biyf = new maw();
        this.biyf.aji(0, 1);
        this.biyf.setName(this.getClass().getName());
        this.biyf.dmj(5);
        this.biyf.cga(0);
        this.biyf.ajj(1, 14);
        this.biyf.ajj(1, 301);
        this.biyf.ajj(1, 12);
        this.biyf.ajj(1, 28);
    }

    @Override
    public void aaa(List list, int n) {
        if (n == 1) {
            this.aaa(list);
        }
    }

    private void aaa(List list) {
        this.biyg.addAll(list);
        this.bvzb = new nvk();
        this.biyf.cga(1);
        this.biye = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    @Override
    public void aae(SFGameTime sFGameTime) {
        this.bvzb.doTick(sFGameTime);
    }

    @Override
    public void aaa(mcz mcz2, int n) {
        super.aaa(mcz2, n);
        if (mcz2.qtc() == 301 && mcz2.qtf().equals("spenefett.worldbuilder.SFWorldbuilderModuleManager")) {
            this.bvzb.aab(mcz2);
        }
        if (mcz2.qtc() == 301 && !mcz2.qtf().equals("spenefett.worldbuilder.SFWorldbuilderModuleManager")) {
            this.bvzb.aaa(mcz2);
        }
        if (mcz2.qtc() == 28 && !mcz2.qtf().equals("spenefett.worldbuilder.SFWorldbuilderModuleManager")) {
            this.bvzb.aaa(mcz2);
        }
        if (mcz2.qtc() == 12 && mcz2.qtf().equals("spenefett.worldbuilder.SFWorldbuilderModuleManager")) {
            this.bvzb.aab(mcz2);
        }
    }
}

