// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.audio;

import java.util.List;
import spenefett.module.SFModuleBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class SFAudioModuleManager
extends SFModuleBase {
    private nsf agw = nsf.sum();
    private int agx = 0;
    private String agy = "SFAudioModule";
    private mcz agz = null;
    private mcz aha = null;
    private mcz ahb = null;

    @Override
    public void abj() {
        this.biyf = new maw();
        this.biyf.aji(0, 1);
        this.biyf.setName(this.getClass().getName());
        this.biyf.dmj(5);
        this.biyf.cga(0);
        this.biyf.ajj(1, 14);
    }

    @Override
    public void aaa(List list, int n) {
        if (n == 1) {
            this.aaa(list);
        }
    }

    private void aaa(List list) {
        this.biyg.addAll(list);
        this.agx = this.agw.bug(this.agy);
        this.biyf.cga(1);
        this.biye = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    @Override
    public void aae(SFGameTime sFGameTime) {
    }
}

